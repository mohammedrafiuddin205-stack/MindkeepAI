# Mindkeep AI — Android starter (v0.1)

This is the first native Android foundation for a local-first personal memory assistant.

## Included
- Kotlin + Jetpack Compose starter interface
- Room/SQLite local memory database
- Save and search DAO foundation
- Reminder notification receiver foundation
- No AI API integration and no network permission declared

## Requirements
- Android Studio (current stable)
- Android SDK 35
- JDK 17
- Gradle 8.9 or compatible Android Studio-managed Gradle

## Open the project
1. Extract the ZIP.
2. Open Android Studio.
3. Choose **Open** and select the `MindkeepAI` folder.
4. Allow Gradle sync.
5. Connect an Android phone with USB debugging enabled, or use an emulator.
6. Press Run.

## Current limitations
This is a starter foundation, not the finished assistant or a tested APK.
- The AI model/runtime is not integrated yet.
- Voice recognition and speech synthesis are not integrated yet.
- The UI currently saves memories through the Room database, but does not yet display the memory list.
- Reminder receiver is present, but reminder creation/scheduling UI is not implemented yet.
- Android 13+ notification permission must be requested at runtime before notifications can appear.
- Exact alarms require the user to grant the relevant special access on supported Android versions. Battery restrictions and OEM policies can affect delivery.

## Development sequence
1. Finish memory list, editing, deletion, and backup.
2. Add date/time parsing and exact/inexact reminder scheduling with permission handling.
3. Integrate a small local LLM through llama.cpp.
4. Add local speech-to-text and text-to-speech models.
5. Add semantic memory retrieval and conversation summarisation.
6. Test on low-, mid-, and high-memory Android devices.

## Privacy
The starter manifest does not request INTERNET permission. All stored memories are in the app's private Room database. This is not yet encrypted; encryption and export controls should be added before storing highly sensitive information.

## Build the APK without installing Android Studio (GitHub Actions)
1. Sign in to GitHub and create a new empty repository.
2. Upload the contents of this project folder to the repository (including the hidden `.github` folder).
3. Open the repository's **Actions** tab and enable Actions if prompted.
4. Select **Build Mindkeep AI APK** and press **Run workflow**. Alternatively, push to `main` to trigger a build.
5. Open the completed workflow run, find **Artifacts**, and download `mindkeep-ai-debug-apk`.
6. Extract the downloaded artifact ZIP and install `app-debug.apk` on your Android phone. You may need to allow installation from your browser or file manager.

The online build requires internet access and a GitHub account, but the installed starter app itself does not request internet permission.
