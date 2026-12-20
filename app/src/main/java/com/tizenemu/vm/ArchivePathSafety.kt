package com.tizenemu.vm

import java.io.File
import java.nio.file.Path

/** Path handling shared by archive extraction and JVM tests. */
internal object ArchivePathSafety {
    fun safeRelativePath(raw: String): String {
        require(raw.isNotBlank() && !raw.startsWith('/') && !Regex("^[A-Za-z]:").containsMatchIn(raw)) {
            "Unsafe absolute path in archive."
        }
        val parts = raw.replace('\\', '/').split('/').filter { it.isNotEmpty() && it != "." }
        require(parts.isNotEmpty() && parts.none { it == ".." || it.indexOf('\u0000') >= 0 }) {
            "Unsafe path in archive."
        }
        return parts.joinToString(File.separator)
    }

    fun resolveGuestSymlink(base: Path, entry: Path, rawTarget: String): Path {
        require(!rawTarget.contains('\u0000')) { "Invalid symlink target." }
        val normalizedBase = base.toAbsolutePath().normalize()
        val target = if (rawTarget.startsWith('/')) normalizedBase.resolve(rawTarget.trimStart('/')).normalize()
        else entry.parent.resolve(rawTarget).normalize()
        require(target.startsWith(normalizedBase)) { "Archive symlink escapes the image directory." }
        return target
    }
}
