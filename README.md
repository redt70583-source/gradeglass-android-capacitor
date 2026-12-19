# Gradeglass — Android App (Capacitor + GitHub Actions)

Zero-local-setup Android build package for **Gradeglass College Companion** with Capacitor 6, `WidgetBridgePlugin` (`pushSnapshot`, `drainPendingActions`, `getPendingDeepLink`), `gradeglass://` deep linking, offline service worker, and Nothing OS dot-matrix icons.

## Get Your Installable APK in 4 Steps (No Android Studio Needed)

1. **Create a new GitHub repository** (public or private) on [github.com/new](https://github.com/new).
2. **Unzip this archive and push / upload all files** to the repository (including the hidden `.github/workflows/build-android-apk.yml` file).
3. Open the **Actions** tab in your GitHub repo — the **Build Gradeglass Android APK** workflow starts automatically (or click **Run workflow**).
4. Once it finishes (~3–4 minutes), click the completed run and download **`Gradeglass-Android-APK`** from the **Artifacts** section. Unzip and install `app-debug.apk` on your Android phone.

## Updating the App Later

Whenever you edit `www/index.html` and push to `main`, GitHub Actions automatically compiles a fresh APK for you.

## Building Locally (Optional)

```bash
npm install
npx cap add android
npx cap sync android
cp native-android/*.java android/app/src/main/java/app/gradeglass/companion/
cd android && ./gradlew assembleDebug
```
