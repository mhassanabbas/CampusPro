# CampusPro

**CampusPro** is an offline-first Android student productivity app written in Kotlin (`com.hassan.campuspro`). It combines task tracking, 75%-rule attendance monitoring, a semester GPA / expected CGPA calculator, and a Pomodoro-style focus timer—built with **zero external dependencies**, pure programmatic Kotlin UI, and local SQLite persistence.

---

## Features

- **Home Dashboard (`DashboardActivity`)**
  - Time-of-day greeting with current date
  - Animated task completion ring (`RingView`)
  - Summary tiles: Pending tasks, Overdue tasks, Overall Attendance %, Semester GPA
  - Top 3 upcoming pending deadlines
  - 7-day focus minutes bar chart (`BarView`)
  - **About / Team** button opening an `AlertDialog` with app info and group members
- **Task Manager (`TasksActivity`, `TaskFormActivity`, `TaskDetailActivity`)**
  - Create, edit, view, share (`Intent.ACTION_SEND`), mark complete/pending, and delete (with confirmation)
  - Live search by title or subject (`TextWatcher`) and filter chips (`All`, `Pending`, `Done`, `Overdue`)
  - Due date picker (`DatePickerDialog`) and priority selector (`High`, `Medium`, `Low`)
  - Rotation-safe form state (manual view IDs + `onSaveInstanceState`)
- **Attendance Tracker (`AttendanceActivity`)**
  - Add subjects via dialog and mark classes `Present` or `Absent`
  - Visual progress bar tinted Teal (≥ 75%) or Red (< 75%)
  - Smart 75%-rule advice (*how many classes you can miss* or *must attend in a row*)
  - Long-press confirmation to delete a subject
- **GPA & Expected CGPA Calculator (`GpaActivity`)**
  - Animated semester GPA ring (`0.00`–`4.00`)
  - Add courses with 1–4 credit hours and grades (`A`, `B+`, `B`, `C+`, `C`, `D+`, `D`, `F`); tap a course card to remove
  - Expected CGPA calculator with previous CGPA and credits persisted in `SharedPreferences("gpa")`
- **Focus Timer (`FocusActivity`)**
  - `25`, `45`, or `60` minute Pomodoro sessions with a live countdown ring
  - Stores absolute end timestamp in `SharedPreferences("focus")` so timing stays accurate across screen switches and rotations
  - Keeps the screen awake during active sessions (`FLAG_KEEP_SCREEN_ON`)
  - Logs completed sessions to SQLite and displays today's total focus minutes

---

## Tech Stack & Build Specs

| Item | Value |
| :--- | :--- |
| Language | Kotlin (AGP built-in Kotlin / KGP `2.2.10`) |
| Package / App ID | `com.hassan.campuspro` |
| Android Gradle Plugin | `9.4.1` |
| Gradle Wrapper | `9.6.0` |
| `compileSdk` | `37` (`android-37.0`) |
| `targetSdk` | `34` |
| `minSdk` | `21` (Android 5.0+) |
| Java Compatibility | `17` |
| External Dependencies | **None** (Android framework + Kotlin stdlib only) |
| UI Approach | Pure programmatic Kotlin UI (no `res/layout/` XML files) |
| Local Storage | `SQLiteOpenHelper` (`campus.db` v1) + `SharedPreferences` |
| Debug APK Size | `0.92 MB` (`962,485` bytes) |

---

## Folder Structure

```text
CampusPro/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/hassan/campuspro/
│       │   ├── AttendanceActivity.kt
│       │   ├── BaseActivity.kt
│       │   ├── Charts.kt
│       │   ├── DashboardActivity.kt
│       │   ├── Database.kt
│       │   ├── FocusActivity.kt
│       │   ├── GpaActivity.kt
│       │   ├── Models.kt
│       │   ├── Rules.kt
│       │   ├── TaskDetailActivity.kt
│       │   ├── TaskFormActivity.kt
│       │   └── TasksActivity.kt
│       └── res/
│           ├── drawable/ic_launcher.xml
│           └── values/
│               ├── strings.xml
│               └── styles.xml
├── docs/
│   ├── CampusPro_Report.html
│   └── VIVA_NOTES.md
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle
├── .gitignore
└── README.md
```

---

## How to Build the Debug APK

1. Ensure the Android SDK (Platform `android-37.0` and Build-Tools `36.0.0`) and a compatible JDK (JDK `17`–`25`) are installed.
2. Create `local.properties` in the project root (ignored by Git) pointing to your SDK, e.g.:
   ```properties
   sdk.dir=C\:\\Users\\<YourUser>\\AppData\\Local\\Android\\Sdk
   ```
3. Run the Gradle wrapper from the `CampusPro/` directory:
   ```powershell
   .\gradlew.bat :app:assembleDebug
   ```
   *(On macOS/Linux: `./gradlew :app:assembleDebug`)*
4. The debug APK will be created at:
   ```text
   app/build/outputs/apk/debug/app-debug.apk
   ```

---

## Group Members

1. **Makhdoom Hassan Abbas** — `1122/FOC/BSIT/F23`
2. **Abdullah Ijaz** — `1112/FOC/BSIT/F23`
3. **Sardar Fahad Ali** — `1165/FOC/BSIT/F23`
