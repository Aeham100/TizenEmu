[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Base experimental de una aplicación Android para ejecutar sistemas Tizen invitados en QEMU real mediante emulación por software TCG.

## Estado

Estado: todavía no es un emulador funcional. El repositorio incluye una interfaz inicial en Kotlin y Jetpack Compose, pero no QEMU compilado para Android, un flujo completo de arranque de imágenes ni un APK probado. El arranque de máquinas virtuales aún no está implementado.

## Build / निर्माण

Objetivo: Android 8.0+, SDK de compilación/objetivo 36, paquete com.tizenemu, Java 17 y arm64-v8a. La compilación requiere Android SDK, NDK, Gradle y acceso a Google Maven y Maven Central. Esta versión no incluye Gradle wrapper ni binarios de QEMU listos.

## QEMU / Emulation

Se planea usar los binarios reales qemu-system-aarch64 y qemu-system-arm, TCG y red de usuario SLIRP. TCG es emulación por software y puede ser lenta. El proyecto está pensado para funcionar como aplicación normal sin root, Shizuku ni adb. La importación, el arranque del invitado, los perfiles, la red, las instantáneas, la grabación y los puentes de hardware aún no están implementados.

## Licencia

La aplicación se proyecta como software libre y de código abierto. QEMU usa GPL-2.0; el código fuente y los avisos correspondientes deben acompañar cualquier distribución. Por ahora no se proporciona un APK.
