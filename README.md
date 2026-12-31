<p align="center">
  <img src="logo.png" alt="Fastcheckr" width="600">
</p>

# Fastcheckr

A simple, light, text-only root checker for Android.

Fastcheckr checks for root when it starts. It has no buttons and no ads. It shows five lines:

1. Welcome!
2. Phone model
3. Root status ("No Root" or "Rooted!")
4. Android version
5. Kernel version

It works on Android 4.0 and newer (minimum API 14).

## Build

You need Java 17 and the Android SDK (platform 34, build-tools 34.0.0).

Debug build:

```
./gradlew assembleDebug
```

Release build (signed):

Create `keystore.properties` in the project root with your key details:

```
storeFile=keystore/fastcheckr-release.jks
storePassword=your-password
keyAlias=fastcheckr
keyPassword=your-password
```

Then run:

```
./gradlew assembleRelease
```

The APK is in `app/build/outputs/apk/release/`.

## Install

```
adb install app/build/outputs/apk/release/app-release.apk
```

## License

MIT
