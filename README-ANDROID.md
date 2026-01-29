Banana — Android Bluetooth chat (module)

This folder contains a minimal Android app module under `app/` that you can open with Android Studio.

How to open

1. In Android Studio choose "Open" and select the `banana/` folder.
2. Let Android Studio sync Gradle and set the Android SDK path if prompted.

Notes & changes applied

- Project scaffold created: `settings.gradle`, root `build.gradle`, and `app/build.gradle`.
- Java sources moved to `app/src/main/java/com/example/banana/` and resources to `app/src/main/res/layout/`.
- Fixed message buffer handling in `BluetoothChatService` to copy buffers before passing them to the UI handler.
- MainActivity now prompts the user to enable Bluetooth if disabled and continues startup after enable.

Next steps

- Open in Android Studio, set SDK location if needed, and run on a device with Bluetooth.
- Consider adding a device picker UI instead of auto-connecting to first paired device.
