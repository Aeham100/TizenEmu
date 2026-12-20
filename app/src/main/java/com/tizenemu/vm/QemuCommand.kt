package com.tizenemu.vm

import java.io.File

/** Generates a conservative system-emulation command line. TCG is mandatory. */
object QemuCommand {
    fun build(config: VmConfig, kernel: File, rootDisk: File, qemuPath: File): List<String> {
        require(kernel.isFile && kernel.canRead()) { "Guest kernel is missing or unreadable." }
        require(rootDisk.isFile && rootDisk.canRead()) { "Guest root disk is missing or unreadable." }
        require(qemuPath.isFile && qemuPath.canExecute()) { "Android QEMU executable is missing or not executable." }
        require(config.architecture == GuestArchitecture.AARCH64 || config.architecture == GuestArchitecture.ARM)
        val machine = "virt"
        val cpu = if (config.architecture == GuestArchitecture.AARCH64) "cortex-a57" else "cortex-a15"
        val diskFormat = if (rootDisk.extension.equals("qcow2", ignoreCase = true)) "qcow2" else "raw"
        val args = mutableListOf(
            qemuPath.absolutePath,
            "-machine", machine,
            "-cpu", cpu,
            "-accel", "tcg,thread=multi",
            "-smp", config.cpuCores.toString(),
            "-m", config.memoryMiB.toString(),
            "-kernel", kernel.absolutePath,
            "-drive", "file=${rootDisk.absolutePath},if=none,format=$diskFormat,id=guestdisk",
            "-device", "virtio-blk-device,drive=guestdisk",
            "-netdev", buildString {
                append("user,id=net0")
                config.portForwards.forEach { forward ->
                    require(forward.protocol == "tcp" || forward.protocol == "udp") { "Unsupported forwarding protocol." }
                    require(forward.hostPort > 1024) { "Forwarded host ports must be above 1024." }
                    append(",hostfwd=").append(forward.protocol.lowercase()).append("::").append(forward.hostPort).append("-:").append(forward.guestPort)
                }
            },
            "-device", "virtio-net-device,netdev=net0",
            "-display", "none",
            "-serial", "stdio",
            "-monitor", "none",
            "-no-reboot"
        )
        return args
    }
}
