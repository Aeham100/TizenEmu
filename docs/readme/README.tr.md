[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Gerçek QEMU içinde TCG yazılım öykünmesiyle Tizen konuk sistemlerini çalıştırmayı amaçlayan deneysel Android uygulama iskeleti.

## Durum

Durum: Bu henüz çalışan bir öykünücü değildir. Depoda ilk Kotlin/Jetpack Compose arayüzü vardır; ancak Android için derlenmiş QEMU, tam imaj başlatma akışı veya test edilmiş APK yoktur. Sanal makine başlatma henüz uygulanmadı.

## Build / निर्माण

Hedef: Android 8.0+, SDK 36, com.tizenemu, Java 17 ve arm64-v8a. Derleme Android SDK, NDK, Gradle ve Google Maven ile Maven Central erişimi gerektirir. Bu sürümde Gradle wrapper ve hazır QEMU ikilileri bulunmaz.

## QEMU / Emulation

Gerçek qemu-system-aarch64 ve qemu-system-arm, TCG ve SLIRP kullanıcı ağı planlanmaktadır. TCG yazılım öykünmesidir ve yavaş olabilir. Uygulama root, Shizuku veya adb olmadan çalışacak şekilde tasarlanmıştır. İmaj içe aktarma, konuk başlatma, profiller, ağ, anlık görüntüler, kayıt ve donanım köprüleri henüz uygulanmadı.

## Lisans

Uygulamanın özgür ve açık kaynaklı olması planlanmaktadır. QEMU GPL-2.0 lisanslıdır; dağıtımlara ilgili kaynak kodu ve bildirimler eklenmelidir. Şu anda APK sunulmamaktadır.
