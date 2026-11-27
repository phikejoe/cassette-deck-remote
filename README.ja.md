# カセットデッキ・リモコン

[简体中文](README.md) · [English](README.en.md) · 日本語

**Sony TC-K700S** 対応の非公式 Android 赤外線リモコンです。**RM-J701** のボタン配置を参考にしています。アカウント、広告、インターネット権限は不要です。ソニーの公式アプリではありません。

[v1.3 APK をダウンロード](https://cassette-deck-remote.phikejoe.chatgpt.site/) · [日本語の操作ガイド](docs/guide.ja.md)

赤外線送信機内蔵の Android 6.0 以降の端末が必要です。初期版で Xiaomi 14 Ultra と TC-K700S の基本動作を確認済みです。アプリは操作信号のみ送信し、音声やデッキの状態は扱いません。最初に再生と停止を試し、録音テストには空のカセットを使ってください。CD シンクロの連動動作は未確認です。

Android Studio で開き Android SDK 35 を導入するか、JDK 17 と Gradle 8.9 で `gradle :app:assembleDebug` を実行します。デバッグ版は `.debug` 付きで、配布版の署名鍵は不要です。不具合報告には端末名、OS、デッキ型番、反応したボタンを記載してください。

オリジナルのソースコードと文書は [MIT ライセンス](LICENSE)です。第三者の商標はライセンス対象外です。

[Deutsch · Kurzanleitung](docs/quickstart.de.md) · [한국어 · 빠른 시작](docs/quickstart.ko.md)

[兼容机型 / Compatibility / 対応機種](docs/compatibility.md)
