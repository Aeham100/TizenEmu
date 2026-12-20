package com.tizenemu.vm

import android.content.Context
import org.json.JSONObject
import java.io.File
import java.util.UUID

/** Persists VM definitions as JSON in the app's private files directory. */
class VmConfigStore(context: Context) {
    private val root = File(context.filesDir, "vms").canonicalFile
    private val configs = File(root, "configs")

    init {
        check(configs.mkdirs() || configs.isDirectory) { "Cannot initialize VM configuration storage." }
    }

    fun save(config: VmConfig): VmConfig {
        val image = File(config.imageDirectory).canonicalFile
        require(image.toPath().startsWith(root.toPath())) { "VM images must remain in private storage." }
        val file = configFile(config.id)
        val temp = File(configs, "${config.id}.json.tmp")
        temp.writeText(config.toJson().toString(), Charsets.UTF_8)
        check(!file.exists() || file.delete()) { "Cannot replace VM configuration." }
        check(temp.renameTo(file)) { "Cannot finalize VM configuration." }
        return config
    }

    fun create(name: String, profile: Profile, image: ImportedImage, memoryMiB: Int, cpuCores: Int): VmConfig {
        require(name.isNotBlank() && name.length <= 64) { "VM name must contain 1 to 64 characters." }
        val id = UUID.randomUUID().toString().replace("-", "")
        return save(VmConfig(id, name.trim(), profile, image.directory, memoryMiB, cpuCores))
    }

    fun list(): List<VmConfig> = configs.listFiles { file -> file.isFile && file.extension == "json" }
        ?.mapNotNull { file -> runCatching { VmConfig.fromJson(JSONObject(file.readText(Charsets.UTF_8))) }.getOrNull() }
        ?.sortedBy { it.name.lowercase() } ?: emptyList()

    fun delete(id: String) {
        check(configFile(id).delete() || !configFile(id).exists()) { "Cannot delete VM configuration." }
    }

    private fun configFile(id: String): File {
        require(id.matches(Regex("[A-Za-z0-9_-]{1,64}"))) { "Invalid VM identifier." }
        return File(configs, "$id.json")
    }
}
