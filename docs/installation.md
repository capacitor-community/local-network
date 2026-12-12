# Installation

```bash
npm install @capacitor-community/local-network
npx cap sync
```

## Requirements

- **Capacitor 9 or later** (`@capacitor/core >= 9.0.0`). The plugin was extracted from the Capacitor 9 core proposal and tracks the same `checkPermissions()` / `requestPermissions()` contract. Version 8.x of this plugin supports Capacitor 8.
- **Android**, for the permission to be enforced. iOS and web always report `granted`.
- **Android 17 (API 37) or later** on the device, and an application that **targets API 37**, for the permission to actually be enforced.

The `ACCESS_LOCAL_NETWORK` permission is declared by this plugin's own Android manifest and merged into your application automatically. You do not need to add it to your `AndroidManifest.xml`.

## Targeting API 37

The permission is only enforced against applications that target API 37 or later.

**Capacitor 9** builds against `compileSdkVersion 37` and AGP 9 infers `targetSdkVersion` from it, so the permission is enforced by default and there is nothing to configure.

**Capacitor 8** ships `targetSdkVersion 36`, so the permission is granted implicitly and this plugin reports `granted` without ever showing a prompt. To opt in, update `android/variables.gradle`:

```gradle
ext {
    compileSdkVersion = 37
    targetSdkVersion = 37
    ...
}
```

`compileSdkVersion` must be at least 37 for the platform APIs to be available. Building against API 37 requires an Android Gradle Plugin that supports it — AGP 9.x or later.

> **Note**
> Upgrading the Android Gradle Plugin to 9 changes how Kotlin is compiled: AGP 9 bundles the Kotlin Gradle Plugin, so an application no longer declares a Kotlin version of its own. This plugin follows the same model and no longer pins one.

Once your application targets API 37, `checkPermissions()` reports the real permission state and `requestPermissions()` shows the system prompt.
