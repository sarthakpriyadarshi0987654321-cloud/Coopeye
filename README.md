# Coopeye

Coopeye is an Android companion for checking public Minecraft Java server status.

## Current v1 foundation
- Native Android app built with Kotlin and Jetpack Compose.
- Clean dark/light interface with a Minecraft-inspired accent.
- Configurable public Java server address (default: `opsurvivalx.aternos.me:16900`).
- Buildable debug APK through GitHub Actions.
- Supabase project integration is planned through environment configuration; no secret/service-role key is stored in the app.

## Important monitoring limits
The app foundation does not claim exact player history yet. Public Minecraft status pings can return incomplete player samples, and polling can miss short sessions. Android widget refresh is also controlled by Android and is not guaranteed every minute.

## Build
Open this repository in Android Studio, or run the **Android Debug APK** GitHub Actions workflow. The workflow uploads `app-debug.apk` as an artifact.

## Backend setup
The Supabase project is separate from this source repository. Configure only a Supabase publishable/anon key in a local, untracked configuration or CI secret when the backend client is implemented. Never put a service-role key in the Android app.
