# 星轨计数器

独立的原生 Android 测试应用。支持计数增加、减少、重置、本地保存和屏幕旋转状态恢复；不请求网络权限，不收集用户数据，不包含 PICO Spatial SDK。

| 配置 | 值 |
| --- | --- |
| 应用名称 | 星轨计数器 |
| GitHub 仓库 | orbit-counter-android-public |
| applicationId / namespace | com.changwenting.orbitcounter |
| versionName | 1.0.1 |
| versionCode | 2 |
| minSdk | 26（Android 8.0） |
| compileSdk / targetSdk | 35 |
| Android Gradle Plugin | 8.7.3 |
| Gradle | 8.9 |
| 构建 JDK | 17 |

## 构建与验证

安装 JDK 17、Android SDK Platform 35 和 Build Tools 35.0.0，通过 ANDROID_HOME 指定 SDK。

```sh
./gradlew assembleRelease testReleaseUnitTest lintRelease
```

输出：`app/build/outputs/apk/release/app-release.apk`。

本仓库的 release 构建禁用调试，但使用本机构建环境的默认 Android 测试签名，目的是便于安装和验证。**仅用于测试，不用于生产上架。** 签名私钥、账号凭据及本地 SDK 配置不提交到仓库。正式发行前请使用自己的签名配置；不同机器上的测试签名可能不同，覆盖安装前请核对证书或卸载旧版本。

## GitHub Release 对应关系

- Tag 和 Release title 都为 `1.0.1`，与 APK versionName 相同。
- Release notes 与 `RELEASE_NOTES.md` 一致，可复制到创作者平台的版本说明。
- Release APK 命名 `orbit-counter-1.0.1.apk`。
- `SHA256SUMS.txt` 用于校验下载的 APK。
- `build-provenance.json` 记录源码完整 Commit ID、APK 名称、包名、版本及哈希。

## 手动验证

1. 安装 APK，确认桌面名称为“星轨计数器”。
2. 打开应用，确认版本为 1.0.1。
3. 点击增加、减少和重置，确认结果正确，计数不会低于零。
4. 增加计数后旋转屏幕，确认计数保留。
5. 关闭并重新打开应用，确认计数保留。

自动测试覆盖增减、重置、零下界、非法初始值、整数溢出边界及恢复初始计数。手动设备验证需要真实设备或模拟器。

此工程与此前私有仓库完全独立，不会修改其名称、包名、可见性或提交。未创建或提交 PICO VibeLab 应用草稿。
