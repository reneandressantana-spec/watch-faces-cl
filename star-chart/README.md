# Star Chart watch face (test build)

This is a Watch Face Format face for the Galaxy Watch Ultra 2. It uses your star-chart image as the dial, with analog hands. The four pills show the date (top), battery (right), steps (bottom) and heart rate (left). In always-on mode the dial dims and only the date and the hour and minute hands stay on.

## 1. Build the APK (one time, on your laptop)
1. Install Android Studio (free) from developer.android.com/studio.
2. Unzip this folder and open it with **File > Open**. Let Gradle sync finish, which downloads the build tools.
3. Choose **Build > Build App Bundle(s) / APK(s) > Build APK(s)**.
4. When it finishes, click **locate**. The file is `app/build/outputs/apk/debug/app-debug.apk`.

## 2. Turn on debugging on the watch
1. On the watch, go to **Settings > About watch > Software information** and tap **Software version** 5 times.
2. Go to **Settings > Developer options** and turn on **ADB debugging** and **Wireless debugging**. Your laptop and watch must be on the same Wi-Fi network.
3. Tap **Wireless debugging > Pair new device**. The watch shows an IP:port and a 6-digit code.

## 3. Install
In Android Studio's **Terminal** tab (adb is at `%LOCALAPPDATA%\Android\Sdk\platform-tools` on Windows):
```
adb pair <IP:port shown on pairing screen>      (enter the 6-digit code)
adb connect <IP:port shown on the Wireless debugging screen>
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 4. Use it
Long-press the current watch face, swipe to **+ Add watch face**, and pick **Star Chart**.

## Tweaking
- Dial image: `app/src/main/res/drawable-nodpi/dial.png` (450x450)
- Layout, hands and readouts: `app/src/main/res/raw/watchface.xml`
- Rebuild and run `adb install -r ...` to update it.
