[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Kerangka aplikasi Android eksperimental untuk menjalankan sistem tamu Tizen di QEMU nyata dengan emulasi perangkat lunak TCG.

## Status

Status: ini belum menjadi emulator yang berfungsi. Repositori berisi antarmuka awal Kotlin dan Jetpack Compose, tetapi belum menyertakan QEMU untuk Android, alur boot image lengkap, atau APK teruji. Menjalankan VM belum diterapkan.

## Build / निर्माण

Target: Android 8.0+, SDK 36, aplikasi com.tizenemu, Java 17, dan arm64-v8a. Build memerlukan Android SDK, NDK, Gradle, serta akses ke Google Maven dan Maven Central. Versi ini tidak menyertakan Gradle wrapper atau biner QEMU siap pakai.

## QEMU / Emulation

Rencana mencakup biner asli qemu-system-aarch64 dan qemu-system-arm, TCG, dan jaringan pengguna SLIRP. TCG adalah emulasi perangkat lunak dan dapat berjalan lambat. Aplikasi dirancang tanpa root, Shizuku, atau adb. Impor image, boot tamu, profil, jaringan, snapshot, perekaman, dan jembatan perangkat keras belum diterapkan.

## Lisensi

Aplikasi direncanakan sebagai perangkat lunak bebas dan sumber terbuka. QEMU berlisensi GPL-2.0; kode sumber dan pemberitahuan terkait harus disertakan dalam distribusi. APK belum tersedia.
