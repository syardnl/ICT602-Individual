# ICT602 Individual Project

Android app (Java) built with Gradle 8.11.1 and Android Gradle Plugin 8.10.1.

## Requirements

- Android Studio (a recent stable release, Meerkat or newer)
- JDK 17 or newer to run Gradle. The JDK bundled with Android Studio (JBR 21) works.
- Android SDK Platform 36 (`compileSdk 36`), plus SDK Build-Tools

## Opening the project

1. Clone the repo, then in Android Studio choose **File > Open** and select the project folder (the one containing `settings.gradle`).
2. Android Studio creates `local.properties` with your SDK path automatically. If it doesn't, create it yourself:
   ```
   sdk.dir=C\:\\Users\\<you>\\AppData\\Local\\Android\\Sdk
   ```
3. If you get a **"Gradle JDK"** error: go to **Settings > Build, Execution, Deployment > Build Tools > Gradle** and set **Gradle JDK** to the bundled JDK (`jbr-21`, or "Embedded JDK"). Then click **Sync Project with Gradle Files**.
4. If you get a **"failed to find target android-36"** / missing SDK error: click the *Install* link in the error, or open **Tools > SDK Manager** and install **Android 16 (API 36)** under *SDK Platforms*.
5. Run the `app` configuration on an emulator or device (API 24 or newer).

## Command line

```
./gradlew assembleDebug      # macOS / Linux
gradlew.bat assembleDebug    # Windows
```

You need `JAVA_HOME` set to a JDK 17+ and either `ANDROID_HOME` set or a `local.properties` file.
