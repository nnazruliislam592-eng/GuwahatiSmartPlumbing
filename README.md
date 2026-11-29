# Guwahati Smart Plumbing — Android source project

A starter native Android booking app for Guwahati Smart Plumbing.

## Included
- Blue/white branded customer booking screen
- English, Hindi and Assamese language selector for key interface labels
- Plumbing service selection, customer name/phone/address, preferred date and time
- Call button: 9577003233
- WhatsApp price enquiry and booking message to +91 98647 46227
- SMS booking message prepared for 9577003233
- Guwahati service-area wording

## Important notification limitation
This starter app does **not** silently deliver WhatsApp messages or SMS in the background. After a customer prepares a booking, Android opens WhatsApp or the SMS app with the business number and message filled in; the customer must press **Send**. Automatic delivery requires a secure backend plus an approved WhatsApp Business Platform provider and an SMS gateway account/API. Never put provider API secrets inside the Android app.

## Build the APK in Android Studio
1. Install the current Android Studio on a computer.
2. Open this folder (`GuwahatiSmartPlumbing`) as an existing project.
3. Allow Android Studio to download the Android Gradle Plugin and SDK components (compile SDK 35).
4. Connect an Android phone or create an emulator, then press **Run** to test.
5. For an installable debug APK, choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**. Android Studio will show the APK location, normally `app/build/outputs/apk/debug/app-debug.apk`.
6. For Google Play, create a signed Android App Bundle (AAB) using **Build > Generate Signed Bundle / APK** and complete Play Console registration, store listing, privacy policy, and required declarations.

## Project settings
- Application ID: `com.guwahati.smartplumbing`
- Version: `1.0.0` (versionCode 1)
- Minimum Android: 6.0 (API 23)
- Target SDK: 35

This is a starter source project, not a Play Store-approved release. Test contact flows and translations on real devices before publishing.
