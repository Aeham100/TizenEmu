package com.tizenemu.vm

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class QemuCommandTest {
    @Test fun generatesOnlySoftwareEmulationAndUserNetworking() {
        val root = createTempDir(prefix = "tizenemu-command-test")
        try {
            val kernel = File(root, "Image").apply { writeText("kernel") }
            val disk = File(root, "rootfs.img").apply { writeText("disk") }
            val qemu = File(root, "qemu").apply { writeText("placeholder"); setExecutable(true) }
            val config = VmConfig(
                id = "test-vm", name = "test", profile = Profile.MOBILE, imageDirectory = root.absolutePath,
                portForwards = listOf(PortForward(hostPort = 26101, guestPort = 26101))
            )
            val args = QemuCommand.build(config, kernel, disk, qemu)
            assertTrue(args.containsAll(listOf("-accel", "tcg,thread=multi", "-netdev")))
            val net = args[args.indexOf("-netdev") + 1]
            assertTrue(net.contains("user,id=net0"))
            assertTrue(net.contains("hostfwd=tcp::26101-:26101"))
            assertEquals(1, args.count { it == "-netdev" })
            assertTrue(args.contains("-display") && args[args.indexOf("-display") + 1] == "none")
            assertTrue(args[args.indexOf("-drive") + 1].contains("format=raw"))
        } finally {
            root.deleteRecursively()
        }
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsLowHostPort() {
        VmConfig("test", "test", Profile.MOBILE, "/tmp", portForwards = listOf(PortForward(hostPort = 1024, guestPort = 26101)))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsDuplicateHostPortRule() {
        VmConfig("test", "test", Profile.MOBILE, "/tmp", portForwards = listOf(
            PortForward(hostPort = 26101, guestPort = 26101), PortForward(hostPort = 26101, guestPort = 26102)
        ))
    }
}
