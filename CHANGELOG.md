# @capacitor-community/local-network

## 9.0.0

Requires Capacitor 9. Version 8.x of this plugin keeps working on Capacitor 8.

- **Breaking:** raise the `@capacitor/core` peer dependency to `>=9.0.0`; the plugin major now tracks the Capacitor major
- Android: compile against API 37 and raise `minSdkVersion` to 26, matching the Capacitor 9 application template
- Android: drop the standalone Kotlin plugin, the `kotlin-stdlib` pin and `kotlinx.serialization`; AGP 9 bundles Kotlin and the plugin configuration is read through `PluginConfig.getBoolean()`. This removes the Kotlin metadata skew described in [#3](https://github.com/capacitor-community/local-network/issues/3)
- Android: ship `proguard-rules.pro` to consuming applications, so plugins stay safe under the R8 release builds that Capacitor 9 enables by default
- iOS: raise the deployment target to 16.0 and resolve Capacitor 9 from `capacitor.git`; the Cordova SPM product is no longer declared, matching Capacitor 9 making Cordova support optional
- Use explicit `.js` extensions in the ESM output and declare `engines.node >=24`
- Document that Capacitor 9 targets API 37 out of the box, so the permission is enforced without extra configuration

## 8.0.1

- Fix the Kotlin metadata conflict that broke compilation with Android Gradle Plugin 9 ([#3](https://github.com/capacitor-community/local-network/issues/3))
- Document that the local network permission is only enforced on applications targeting API 37
- Add continuous integration and an automated npm release workflow

## 8.0.0

- Initial release
