# 卡座遥控 · Cassette Deck Remote

简体中文 · [English](README.en.md) · [日本語](README.ja.md)

一款面向 **Sony TC-K700S** 的独立安卓红外遥控器，参考 **RM-J701** 的按键布局。没有账号、广告或联网权限。机型与商标只用于描述兼容性，不是索尼官方应用。

**[下载 v1.3 APK](https://cassette-deck-remote.phikejoe.chatgpt.site/)** · [中文操作指南](docs/guide.zh-CN.md) · [English guide](docs/guide.en.md) · [日本語ガイド](docs/guide.ja.md)

## 使用与兼容性

需要有内置红外发射器的 Android 手机（Android 6.0 或更新）。早期版本已在小米 14 Ultra 与 TC-K700S 组合上试通，未逐键实测全部版本或机型。先手动开机、对准接收窗，试播放和停止；录音请用空白带。红外只能发送按键，不传音频或读取卡座状态。

磁带区支持常用播放、选曲、录音操作。底排 CD SYNCHRO 的 STOP／START 分别发送卡座停止、暂停／继续；不是已验证的 CD 联动。STANDBY 与 CD 区其他按键面向兼容 CD 机，本项目没有实测 CD 联动。

## 从源码构建

用 Android Studio 打开项目根目录，安装 Android SDK 35；或用 JDK 17 和 Gradle 8.9 执行 `gradle :app:assembleDebug`。调试包使用 `.debug` 后缀，可以和原发布版共存。公开 APK 的签名私钥不属于本仓库。构建工具版本见 [AGP 8.7 官方文档](https://developer.android.com/build/releases/agp-8-7-0-release-notes)。

## 验证与反馈

红外采用 Sony12 / SIRC，40 kHz。协议测试：`javac -d /tmp/cassette-test app/src/main/java/cn/yuantuo/rmj701/Sirc.java tests/VerifySirc.java && java -cp /tmp/cassette-test cn.yuantuo.rmj701.VerifySirc`。这个测试校验信号，不代替真机验证。

欢迎在 Issues 报告「手机型号 + 系统版本 + 卡座型号 + 哪些键有效」。不要附序列号或其他个人资料。

[MIT 许可](LICENSE)适用于本项目原创代码与说明，不授予第三方商标权利。未随库分发第三方说明书扫描件、遥控器照片或红外数据库。

[Deutsch · Kurzanleitung](docs/quickstart.de.md) · [한국어 · 빠른 시작](docs/quickstart.ko.md)

[兼容机型 / Compatibility / 対応機種](docs/compatibility.md)
