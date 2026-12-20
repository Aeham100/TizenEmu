package com.tizenemu.vm

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Paths

class ArchivePathSafetyTest {
    @Test fun normalizesArchiveSeparators() {
        assertEquals("etc${java.io.File.separator}config", ArchivePathSafety.safeRelativePath("./etc\\config"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsParentTraversal() {
        ArchivePathSafety.safeRelativePath("../../private/escape")
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsAbsoluteArchiveEntry() {
        ArchivePathSafety.safeRelativePath("/data/outside")
    }

    @Test fun absoluteGuestSymlinkIsRebasedInsideImage() {
        val base = Paths.get("/private/vms/image")
        val link = base.resolve("bin/sh")
        val target = ArchivePathSafety.resolveGuestSymlink(base, link, "/usr/bin/busybox")
        assertTrue(target.startsWith(base))
        assertEquals(base.resolve("usr/bin/busybox"), target)
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsEscapingRelativeSymlink() {
        val base = Paths.get("/private/vms/image")
        ArchivePathSafety.resolveGuestSymlink(base, base.resolve("bin/tool"), "../../../../outside")
    }
}
