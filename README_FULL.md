# FitTrack SA - Prototype (Full)

## Overview
This repository contains the FitTrack SA Android app (Kotlin) and a prototype backend (Node.js + SQLite).
The project implements:
- Google SSO (Firebase Google Sign-In).
- Offline-first local storage using Room.
- Settings screen with toggles persisted locally.
- REST API (backend/) providing /activities and /activity endpoints (SQLite).
- GitHub Actions workflows for Android build and backend tests.
- Unit test skeletons and backend tests.


## Configure Firebase Google Sign-In
1. Create a Firebase project at https://console.firebase.google.com/
2. Add an Android app and download `google-services.json` into `app/`.
3. Copy the `Web client ID` into `app/src/main/res/values/strings.xml` as `default_web_client_id`.
4. Add Firebase SDK setup to Gradle (google-services plugin) and set up SHA-1 fingerprint.

## Deploying the backend (quick ways)
- **Render.com**: create a new service from your GitHub repo (Node), it will detect package.json.
- **Fly.io / Heroku / Railway**: also support Node.js apps—use Dockerfile if needed.
- Locally: run `npm ci` then `node index.js` inside `backend/`.

## GitHub Actions
- `.github/workflows/android-build.yml` builds the Android app with Gradle.
- `.github/workflows/backend-ci.yml` runs Node.js tests for the backend.

## Tests
- Android unit test skeleton in `app/src/test`.
- Backend Jest test in `backend/test`.

## Next improvements (for POE submission)
- Implement full login/register UI for email/password.
- Implement RecyclerViews + Adapters for activities/nutrition.
- Implement WorkManager for periodic sync and robust conflict resolution.
- Secure backend with authentication (JWT) and connect Firebase Auth to backend for user identity verification.
- Add integration tests and Espresso UI tests.

## Credits & References
- Design inspired by Google Fit, MyFitnessPal, and Strava.
- Android and Firebase official documentation.



## Complete setup instructions (step-by-step)

### 1) Prepare local environment

- Install Android Studio (Arctic Fox or later), Node.js (>=18), Docker (optional), and Git.

### 2) Configure Firebase (Google SSO + Email/Password)

1. Go to https://console.firebase.google.com/
2. Create a project (FitTrack-SA-Prototype)
3. Add an Android app with package name `za.co.fittrack`.
4. Add SHA-1 fingerprint from Android Studio (Gradle tasks -> signingReport) for debug and release.
5. Download `google-services.json` and place it into `app/`.
6. In Firebase Authentication -> Sign-in method: enable Google and Email/Password.
7. Copy the Web client ID (OAuth 2.0 client) and put it in `app/src/main/res/values/strings.xml` as `default_web_client_id` (replace placeholder).

### 3) Backend deployment 

1. Sign up at Render (https://render.com) and create a new Web Service from GitHub.
2. Connect your GitHub repository and pick the `backend/` folder (or root) with `package.json`.
3. Set the start command: `node index.js` and set the port to 3000.
4. Deploy. After deploy, note the service URL 
5. Update `app/src/main/java/za/co/fittrack/network/ApiClient.kt` replacing `URL` with your deployed backend URL (ensure it ends with `/`).

### 4) Running locally

- Backend: `cd backend && npm ci && node index.js` (or use Docker: `docker build -t fittrack-backend . && docker run -p3000:3000 fittrack-backend`)
- Android: Open project in Android Studio, add google-services.json, build and run on device.

### 5) GitHub and CI

1. Create a new repo on GitHub.
2. From project root:
   ```bash
   git init
   git add .
   git commit -m "FitTrack SA complete prototype"
   git branch -M main
   git remote add origin git@github.com:<your-username>/FitTrackSA.git
   git push -u origin main
   ```
3. The `.github/workflows` included will run on push. Ensure secrets (if any) are added in GitHub repo settings.



### 7) Automated tests

- Backend tests: `cd backend && npm test` (Jest runs `backend/test`).
- Android: `./gradlew test` will run unit tests; you can add Espresso tests for UI verification.

## Notes
- The prototype includes working SSO skeleton, settings, REST API connectivity, version control readiness, CI workflows, logging, and basic automated tests as required.

