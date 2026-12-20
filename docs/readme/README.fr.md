[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Structure expérimentale d’application Android destinée à exécuter des systèmes invités Tizen dans un véritable QEMU avec émulation logicielle TCG.

## État 

État : ce projet n’est pas encore un émulateur fonctionnel. Le dépôt contient une première interface Kotlin/Jetpack Compose, mais ni QEMU compilé pour Android, ni chaîne complète de démarrage d’image, ni APK vérifié. Le démarrage d’une machine virtuelle n’est pas encore implémenté.

## Build / निर्माण

Cible : Android 8.0+, SDK de compilation/cible 36, application com.tizenemu, Java 17 et arm64-v8a. La compilation nécessite Android SDK, NDK, Gradle et l’accès aux dépôts Google Maven et Maven Central. Cette version ne contient ni Gradle wrapper ni binaires QEMU prêts à l’emploi.

## QEMU / Emulation

Le projet prévoit les véritables exécutables qemu-system-aarch64 et qemu-system-arm, TCG et le réseau utilisateur SLIRP. TCG est une émulation logicielle qui peut être lente. L’application est conçue pour fonctionner sans root, Shizuku ni adb. Import d’archives, démarrage invité, profils, réseau, instantanés, enregistrement et passerelles matérielles ne sont pas encore implémentés.

## Licence

L’application est prévue comme logiciel libre. QEMU est sous GPL-2.0 ; le code source correspondant et les mentions doivent accompagner toute distribution. Aucun APK n’est fourni pour le moment.
