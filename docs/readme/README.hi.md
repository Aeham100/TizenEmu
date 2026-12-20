[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

वास्तविक QEMU में TCG सॉफ़्टवेयर इम्यूलेशन के साथ Tizen गेस्ट सिस्टम चलाने के लिए प्रयोगात्मक Android ऐप ढाँचा।

## स्थिति

स्थिति: यह अभी काम करने वाला एमुलेटर नहीं है। रिपॉज़िटरी में Kotlin और Jetpack Compose का शुरुआती इंटरफ़ेस है, लेकिन Android के लिए बनाया QEMU, पूरा इमेज बूट प्रवाह या परीक्षण किया हुआ APK शामिल नहीं है। VM शुरू करना अभी लागू नहीं है।

## Build / निर्माण

लक्ष्य: Android 8.0+, SDK 36, com.tizenemu, Java 17 और arm64-v8a। बिल्ड के लिए Android SDK, NDK, Gradle और Google Maven तथा Maven Central तक पहुँच चाहिए। इस संस्करण में Gradle wrapper या तैयार QEMU बाइनरी नहीं हैं।

## QEMU / Emulation

असली qemu-system-aarch64 और qemu-system-arm, TCG और SLIRP उपयोगकर्ता नेटवर्क की योजना है। TCG सॉफ़्टवेयर इम्यूलेशन है और धीमा हो सकता है। ऐप root, Shizuku या adb के बिना चलने के लिए बनाया जा रहा है। इमेज आयात, गेस्ट बूट, प्रोफ़ाइल, नेटवर्क, स्नैपशॉट, रिकॉर्डिंग और हार्डवेयर ब्रिज अभी लागू नहीं हैं।

## लाइसेंस

ऐप को मुक्त और ओपन-सोर्स सॉफ़्टवेयर के रूप में बनाया जाना है। QEMU GPL-2.0 के अंतर्गत है; वितरण के साथ संबंधित स्रोत और सूचनाएँ देनी होंगी। अभी APK उपलब्ध नहीं है.
