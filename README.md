# Oh Waiter!

An Android arcade game built in Java by a five-person team. Get your waiter to the table at the top of the screen. Dodge moving obstacles, ride plates across the conveyor belts and protect your score.

## Play

Choose a username, character and difficulty. Tap above or below the waiter to move one row. Tap to either side at the waiter’s height to move horizontally. Reaching a new row earns points. A collision costs a life and roughly half your score.

## Build for Android

Open the repository root in Android Studio. Set the Gradle JDK to **17**, install **Android SDK Platform 33**, and let the bundled Gradle 7.5 wrapper sync. Run the `app` configuration on an Android 11 (API 30) or newer device or emulator. A portrait display around 1080 pixels wide best matches the fixed game coordinates.

From the repository root on macOS or Linux, run

```sh
./gradlew testDebugUnitTest assembleDebug
```

On Windows, use `.\gradlew.bat testDebugUnitTest assembleDebug`. The debug APK appears at `app/build/outputs/apk/debug/app-debug.apk`.

## Game logic

[GameView](app/src/main/java/com/example/roadjump/GameView.java) handles touch input and draws the board. The [local JUnit tests](app/src/test/java/com/example/roadjump) exercise the plain Java player, obstacle and plate classes. They cover grid boundaries, scoring, life loss, plate movement, and recovery after collisions. Run `testDebugUnitTest` alone to check the logic without starting an emulator.
