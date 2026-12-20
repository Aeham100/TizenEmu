[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Estrutura experimental de aplicativo Android para executar sistemas convidados Tizen no QEMU real com emulação por software TCG.

## Estado

Estado: ainda não é um emulador funcional. O repositório contém uma interface inicial em Kotlin e Jetpack Compose, mas não inclui QEMU compilado para Android, um fluxo completo de inicialização de imagens nem um APK testado. A inicialização da VM ainda não foi implementada.

## Build / निर्माण

Alvo: Android 8.0+, SDK de compilação/alvo 36, pacote com.tizenemu, Java 17 e arm64-v8a. A compilação requer Android SDK, NDK, Gradle e acesso ao Google Maven e Maven Central. Esta versão não inclui Gradle wrapper nem binários prontos do QEMU.

## QEMU / Emulation

O plano é usar os binários reais qemu-system-aarch64 e qemu-system-arm, TCG e rede de usuário SLIRP. TCG é emulação por software e pode ser lenta. O projeto foi pensado para funcionar como aplicativo normal sem root, Shizuku ou adb. Importação, inicialização do convidado, perfis, rede, snapshots, gravação e pontes de hardware ainda não foram implementados.

## Licença

O aplicativo é planejado como software livre e de código aberto. O QEMU é GPL-2.0; o código-fonte e os avisos aplicáveis devem acompanhar qualquer distribuição. Nenhum APK é fornecido no momento.
