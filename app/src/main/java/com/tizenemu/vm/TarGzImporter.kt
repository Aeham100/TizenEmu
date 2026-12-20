package com.tizenemu.vm

import android.content.ContentResolver
import android.net.Uri
import java.io.BufferedInputStream
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.Path
import java.util.UUID
import java.util.zip.GZIPInputStream

/** Imports regular files and confined links from gzip-compressed tar archives into private storage. */
class TarGzImporter(private val resolver: ContentResolver, private val vmRoot: File) {
    companion object {
        private const val BLOCK = 512
        private const val MAX_ENTRIES = 100_000
        private const val MAX_PATH_LENGTH = 1024
        private const val MAX_FILE_BYTES = 20L * 1024 * 1024 * 1024
        private const val MAX_EXTENSION_BYTES = 64 * 1024
    }

    fun importArchive(uri: Uri, displayName: String, onProgress: (Long) -> Unit = {}): ImportedImage {
        require(displayName.endsWith(".tar.gz", ignoreCase = true) || displayName.endsWith(".tgz", ignoreCase = true)) {
            "Choose a .tar.gz or .tgz Tizen archive."
        }
        if (!vmRoot.exists() && !vmRoot.mkdirs()) error("Cannot create private VM storage.")
        val destination = File(vmRoot, "import-${UUID.randomUUID()}")
        check(destination.mkdir()) { "Cannot create the image directory." }
        var completed = false
        try {
            val names = ArrayList<String>()
            var totalBytes = 0L
            resolver.openInputStream(uri)?.use { raw ->
                GZIPInputStream(BufferedInputStream(raw, 64 * 1024), 64 * 1024).use { input ->
                    val header = ByteArray(BLOCK)
                    var entries = 0
                    var pendingPath: String? = null
                    var pendingLinkName: String? = null
                    var globalPath: String? = null
                    while (true) {
                        val headerBytes = readFully(input, header, BLOCK)
                        if (headerBytes == -1) break
                        require(headerBytes == BLOCK) { "Archive ended inside a header." }
                        if (header.all { it == 0.toByte() }) break
                        require(validChecksum(header)) { "Archive header checksum is invalid." }
                        require(++entries <= MAX_ENTRIES) { "Archive contains too many entries." }

                        val base = tarString(header, 0, 100)
                        val prefix = tarString(header, 345, 155)
                        val headerPath = (if (prefix.isBlank()) base else "$prefix/$base").replace('\\', '/')
                        val size = parseOctal(header, 124, 12)
                        val type = header[156].toInt().toChar()
                        var linkName = tarString(header, 157, 100)

                        // Support ustar PAX metadata and GNU long-name records without trusting paths.
                        if (type == 'x' || type == 'g' || type == 'L' || type == 'K') {
                            require(size <= MAX_EXTENSION_BYTES) { "Archive extension header is too large." }
                            val extension = readBytesExactly(input, size.toInt())
                            skipExactly(input, paddedSize(size) - size)
                            when (type) {
                                'L' -> pendingPath = extension.toString(Charsets.UTF_8).trimEnd('\u0000', '\n')
                                'K' -> pendingLinkName = extension.toString(Charsets.UTF_8).trimEnd('\u0000', '\n')
                                'x' -> parsePax(extension).forEach { (key, value) ->
                                    if (key == "path") pendingPath = value
                                    if (key == "linkpath") pendingLinkName = value
                                }
                                'g' -> parsePax(extension).forEach { (key, value) -> if (key == "path") globalPath = value }
                            }
                            continue
                        }

                        val path = (pendingPath ?: globalPath ?: headerPath).replace('\\', '/')
                        linkName = pendingLinkName ?: linkName
                        pendingPath = null
                        pendingLinkName = null
                        require(path.length <= MAX_PATH_LENGTH) { "Archive path is too long." }
                        val relative = safeRelativePath(path)
                        val basePath = destination.toPath().toRealPath()
                        val entryPath = basePath.resolve(relative).normalize()
                        require(entryPath.startsWith(basePath)) { "Archive entry escapes its private image directory." }

                        when (type) {
                            '5' -> {
                                val dir = File(destination, relative)
                                dir.parentFile?.let { parent ->
                                    check(parent.mkdirs() || parent.isDirectory)
                                    require(parent.canonicalFile.toPath().startsWith(basePath)) { "Archive directory escapes its image directory." }
                                }
                                check(dir.mkdirs() || dir.isDirectory) { "Cannot create archive directory." }
                                skipExactly(input, paddedSize(size))
                            }
                            '2' -> {
                                require(linkName.isNotBlank()) { "Archive symlink has no target." }
                                entryPath.parent?.let { parent ->
                                    check(parent.toFile().mkdirs() || parent.toFile().isDirectory)
                                    require(parent.toRealPath().startsWith(basePath)) { "Symlink parent escapes the image directory." }
                                }
                                require(!Files.exists(entryPath, LinkOption.NOFOLLOW_LINKS)) { "Duplicate archive path: $path" }
                                val target = resolveGuestSymlink(basePath, entryPath, linkName)
                                Files.createSymbolicLink(entryPath, entryPath.parent.relativize(target))
                                skipExactly(input, paddedSize(size))
                                names += relative
                            }
                            '1' -> {
                                require(linkName.isNotBlank()) { "Archive hardlink has no target." }
                                val target = basePath.resolve(safeRelativePath(linkName)).normalize()
                                require(target.startsWith(basePath) && target.toRealPath().startsWith(basePath) && Files.isRegularFile(target)) {
                                    "Archive hardlink target is missing or unsafe."
                                }
                                entryPath.parent?.let { parent ->
                                    check(parent.toFile().mkdirs() || parent.toFile().isDirectory)
                                    require(parent.toRealPath().startsWith(basePath)) { "Hardlink parent escapes the image directory." }
                                }
                                require(!Files.exists(entryPath, LinkOption.NOFOLLOW_LINKS)) { "Duplicate archive path: $path" }
                                Files.createLink(entryPath, target)
                                skipExactly(input, paddedSize(size))
                                names += relative
                            }
                            '\u0000', '0' -> {
                                require(size <= MAX_FILE_BYTES) { "A file in the archive is too large." }
                                require(totalBytes + size <= MAX_FILE_BYTES) { "Archive expands beyond the 20 GiB safety limit." }
                                require(size <= destination.usableSpace) { "Not enough free app storage for this archive." }
                                val out = File(destination, relative)
                                out.parentFile?.let { parent ->
                                    check(parent.mkdirs() || parent.isDirectory)
                                    require(parent.canonicalFile.toPath().startsWith(basePath)) { "Archive file parent escapes the image directory." }
                                }
                                require(!Files.exists(entryPath, LinkOption.NOFOLLOW_LINKS)) { "Duplicate archive path: $path" }
                                FileOutputStream(out).use { sink ->
                                    val buf = ByteArray(64 * 1024)
                                    var remaining = size
                                    while (remaining > 0) {
                                        val count = input.read(buf, 0, minOf(buf.size.toLong(), remaining).toInt())
                                        if (count < 0) error("Archive ended inside $path")
                                        sink.write(buf, 0, count)
                                        remaining -= count
                                    }
                                }
                                skipExactly(input, paddedSize(size) - size)
                                totalBytes += size
                                names += relative
                                onProgress(totalBytes)
                            }
                            else -> skipExactly(input, paddedSize(size)) // Ignore devices and other special nodes.
                        }
                    }
                }
            } ?: error("The selected document could not be opened.")
            require(names.isNotEmpty()) { "The archive did not contain regular files." }
            completed = true
            return ImportedImage.fromDirectory(destination, displayName).copy(extractedBytes = totalBytes)
        } finally {
            if (!completed) destination.deleteRecursively()
        }
    }

    private fun resolveGuestSymlink(base: Path, entry: Path, rawTarget: String): Path {
        require(!rawTarget.contains('\u0000')) { "Invalid symlink target." }
        val target = if (rawTarget.startsWith('/')) base.resolve(rawTarget.trimStart('/')).normalize()
        else entry.parent.resolve(rawTarget).normalize()
        require(target.startsWith(base)) { "Archive symlink escapes the image directory." }
        return target
    }

    private fun safeRelativePath(raw: String): String {
        require(raw.isNotBlank() && !raw.startsWith('/') && !Regex("^[A-Za-z]:").containsMatchIn(raw)) { "Unsafe absolute path in archive." }
        val parts = raw.split('/').filter { it.isNotEmpty() && it != "." }
        require(parts.isNotEmpty() && parts.none { it == ".." || it.indexOf('\u0000') >= 0 }) { "Unsafe path in archive." }
        return parts.joinToString(File.separator)
    }

    private fun parseOctal(bytes: ByteArray, start: Int, length: Int): Long {
        val field = String(bytes, start, length, Charsets.US_ASCII).trim('\u0000', ' ')
        if (field.isEmpty()) return 0L
        require(field.all { it in '0'..'7' }) { "Unsupported archive size encoding." }
        return field.toLong(8)
    }

    private fun validChecksum(header: ByteArray): Boolean {
        val expected = runCatching { parseOctal(header, 148, 8) }.getOrNull() ?: return false
        val actual = header.indices.sumOf { i -> if (i in 148..155) 32L else header[i].toInt().and(0xff).toLong() }
        return actual == expected
    }

    private fun parsePax(bytes: ByteArray): Map<String, String> {
        val data = bytes.toString(Charsets.UTF_8)
        val values = linkedMapOf<String, String>()
        var offset = 0
        while (offset < data.length) {
            val space = data.indexOf(' ', offset)
            if (space < 0) break
            val recordLength = data.substring(offset, space).toIntOrNull() ?: break
            if (recordLength <= space - offset + 1 || offset + recordLength > data.length) break
            val recordEnd = offset + recordLength
            val record = data.substring(space + 1, if (data.getOrNull(recordEnd - 1) == '\n') recordEnd - 1 else recordEnd)
            val separator = record.indexOf('=')
            if (separator > 0) values[record.substring(0, separator)] = record.substring(separator + 1)
            offset = recordEnd
        }
        return values
    }

    private fun tarString(bytes: ByteArray, start: Int, length: Int): String {
        var end = start
        while (end < start + length && bytes[end] != 0.toByte()) end++
        return String(bytes, start, end - start, Charsets.UTF_8)
    }

    private fun paddedSize(size: Long): Long = ((size + BLOCK - 1) / BLOCK) * BLOCK

    private fun readBytesExactly(input: InputStream, length: Int): ByteArray {
        val bytes = ByteArray(length)
        var offset = 0
        while (offset < length) {
            val count = input.read(bytes, offset, length - offset)
            if (count < 0) error("Archive ended inside an extension record.")
            offset += count
        }
        return bytes
    }

    private fun skipExactly(input: InputStream, amount: Long) {
        var remaining = amount
        val buffer = ByteArray(8192)
        while (remaining > 0) {
            val skipped = input.skip(remaining)
            if (skipped > 0) remaining -= skipped
            else {
                val read = input.read(buffer, 0, minOf(buffer.size.toLong(), remaining).toInt())
                if (read < 0) error("Archive ended unexpectedly.")
                remaining -= read
            }
        }
    }

    private fun readFully(input: InputStream, bytes: ByteArray, length: Int): Int {
        var offset = 0
        while (offset < length) {
            val count = input.read(bytes, offset, length - offset)
            if (count < 0) return if (offset == 0) -1 else offset
            offset += count
        }
        return offset
    }
}
