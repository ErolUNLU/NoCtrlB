# No Ctrl+B (Minecraft 1.20.1 Forge)

Ctrl+B kısayolunu (Anlatıcı / Narrator aç-kapa) devre dışı bırakır. Sadece istemci tarafında çalışır, sunucuya kurmaya gerek yoktur.

## Derleme

Gereken: **Java 17 JDK** (ör. Adoptium Temurin 17).

Windows:
```
gradlew.bat build
```
Linux / macOS:
```
./gradlew build
```

İlk derleme Forge ve Minecraft dosyalarını indirdiği için 5-10 dakika sürebilir.

Çıkan dosya: `build/libs/noctrlb-1.0.0.jar` → bunu `.minecraft/mods` klasörüne at.

## Test (isteğe bağlı)
```
gradlew runClient
```
