# Cassette Deck Remote

[简体中文](README.md) · English · [日本語](README.ja.md)

Independent Android infrared remote for the **Sony TC-K700S**, with a layout inspired by the **RM-J701**. No account, ads, or Internet permission. Not affiliated with Sony.

[Download v1.3 APK](https://cassette-deck-remote.phikejoe.chatgpt.site/) · [English operating guide](docs/guide.en.md)

Use an Android 6.0+ phone with a built-in IR blaster. Basic operation was confirmed on an earlier build with a Xiaomi 14 Ultra and a TC-K700S. The app sends commands only; it does not transmit audio or read deck state. Start by testing Play and Stop, and use a blank cassette for recording tests. The CD SYNCHRO aliases are not verified to synchronize a CD player and the deck.

Open this project in Android Studio with SDK 35, or use JDK 17 and Gradle 8.9 to run `gradle :app:assembleDebug`. The debug package has a `.debug` suffix and does not require the release signing key. See the Chinese README for the standalone SIRC test. Feedback: include phone and Android versions, deck model, and working buttons in an issue.

[MIT license](LICENSE) for the original source and documentation; third-party trademarks are not licensed.

[Deutsch · Kurzanleitung](docs/quickstart.de.md) · [한국어 · 빠른 시작](docs/quickstart.ko.md)

[兼容机型 / Compatibility / 対応機種](docs/compatibility.md)
