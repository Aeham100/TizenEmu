[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Struttura sperimentale di un’app Android per eseguire sistemi guest Tizen in QEMU reale con emulazione software TCG.

## Stato

Stato: non è ancora un emulatore funzionante. Il repository contiene una prima interfaccia Kotlin/Jetpack Compose, ma non QEMU compilato per Android, un flusso completo di avvio delle immagini o un APK verificato. L’avvio della VM non è ancora implementato.

## Build / निर्माण

Obiettivo: Android 8.0+, SDK di compilazione/destinazione 36, pacchetto com.tizenemu, Java 17 e arm64-v8a. La compilazione richiede Android SDK, NDK, Gradle e accesso a Google Maven e Maven Central. Questa versione non include Gradle wrapper né binari QEMU pronti.

## QEMU / Emulation

Il progetto prevede i veri eseguibili qemu-system-aarch64 e qemu-system-arm, TCG e rete utente SLIRP. TCG è emulazione software e può essere lenta. L’app è progettata per funzionare senza root, Shizuku o adb. Importazione, avvio guest, profili, rete, snapshot, registrazione e bridge hardware non sono ancora implementati.

## Licenza

L’app è prevista come software libero e open source. QEMU è distribuito con GPL-2.0; sorgenti e avvisi applicabili devono accompagnare ogni distribuzione. Al momento non è fornito alcun APK.
