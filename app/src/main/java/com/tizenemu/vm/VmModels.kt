package com.tizenemu.vm

import java.io.File
import org.json.JSONArray
import org.json.JSONObject

/** Persisted VM configuration. Deliberately contains no host-privilege or acceleration mode. */
data class VmConfig(
    val id: String,
    val name: String,
    val profile: Profile,
    val imageDirectory: String,
    val memoryMiB: Int = 1024,
    val cpuCores: Int = 2,
    val architecture: GuestArchitecture = GuestArchitecture.AARCH64,
    val network: GuestNetwork = GuestNetwork.WIFI,
    val guestLanguage: String = "auto",
    val performancePreset: String = "balanced",
    val portForwards: List<PortForward> = emptyList(),
    val sharedFolder: String? = null,
) {
    init {
        require(id.matches(Regex("[A-Za-z0-9_-]{1,64}")))
        require(memoryMiB in 256..16384)
        require(cpuCores in 1..16)
        require(portForwards.all {
            it.hostPort in 1025..65535 && it.guestPort in 1..65535 &&
                it.protocol.lowercase() in setOf("tcp", "udp")
        })
        require(portForwards.map { it.protocol.lowercase() to it.hostPort }.distinct().size == portForwards.size) {
            "Port forwarding rules cannot reuse the same protocol and host port."
        }
    }

    fun toJson(): JSONObject = JSONObject()
        .put("id", id).put("name", name).put("profile", profile.name.lowercase())
        .put("imageDirectory", imageDirectory).put("memoryMiB", memoryMiB).put("cpuCores", cpuCores)
        .put("architecture", architecture.name.lowercase()).put("network", network.name.lowercase())
        .put("guestLanguage", guestLanguage).put("performancePreset", performancePreset)
        .put("portForwards", JSONArray().also { array -> portForwards.forEach { array.put(JSONObject().put("protocol", it.protocol).put("hostPort", it.hostPort).put("guestPort", it.guestPort)) } })
        .put("sharedFolder", sharedFolder)

    companion object {
        fun fromJson(json: JSONObject): VmConfig = VmConfig(
            id = json.getString("id"), name = json.getString("name"),
            profile = Profile.valueOf(json.getString("profile").uppercase()),
            imageDirectory = json.getString("imageDirectory"),
            memoryMiB = json.optInt("memoryMiB", 1024), cpuCores = json.optInt("cpuCores", 2),
            architecture = GuestArchitecture.valueOf(json.optString("architecture", "aarch64").uppercase()),
            network = GuestNetwork.valueOf(json.optString("network", "wifi").uppercase()),
            guestLanguage = json.optString("guestLanguage", "auto"),
            performancePreset = json.optString("performancePreset", "balanced"),
            portForwards = json.optJSONArray("portForwards")?.let { a ->
                (0 until a.length()).map { i -> a.getJSONObject(i).let { PortForward(it.optString("protocol", "tcp"), it.getInt("hostPort"), it.getInt("guestPort")) } }
            } ?: emptyList(), sharedFolder = json.optString("sharedFolder").takeIf { it.isNotBlank() && it != "null" }
        )
    }
}

enum class Profile { MOBILE, TV, WATCH }
enum class GuestArchitecture { AARCH64, ARM }
enum class GuestNetwork { WIFI, ETHERNET }
data class PortForward(val protocol: String = "tcp", val hostPort: Int, val guestPort: Int)

data class ImportedImage(
    val directory: String,
    val archiveName: String,
    val extractedBytes: Long,
    val files: List<String>,
    val kernelCandidates: List<String>,
    val rootCandidates: List<String>,
) {
    val looksBootable: Boolean get() = kernelCandidates.isNotEmpty() && rootCandidates.isNotEmpty()

    companion object {
        fun fromDirectory(directory: File, archiveName: String): ImportedImage {
            require(directory.isDirectory)
            val files = directory.walkTopDown().filter { it.isFile }.map { it.relativeTo(directory).invariantSeparatorsPath }.toList()
            val lower = files.map(String::lowercase)
            return ImportedImage(
                directory.absolutePath, archiveName, files.sumOf { File(directory, it).length() }, files,
                files.filterIndexed { i, _ ->
                    val p = lower[i].substringAfterLast('/')
                    p == "kernel" || p.startsWith("zimage") || p == "image" || p.contains("vmlinuz") || p.endsWith(".kernel")
                },
                files.filterIndexed { i, _ ->
                    val p = lower[i].substringAfterLast('/')
                    p.contains("rootfs") || p.contains("root.img") || p.contains("rootfs.img") || p.endsWith(".ext4") || p.endsWith(".qcow2")
                }
            )
        }
    }
}
