<div align="center">

<img src="./docs/assets/hero-banner.svg" alt="CampusPro — Offline-first Android Kotlin student productivity suite" width="100%" />

<br />

<!-- Shields.io Badge Row -->
<p>
  <img src="https://img.shields.io/badge/Kotlin-2.2.10%20(AGP%20Built--in)-6C5CE7?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Android-API%2021%E2%80%9337-00CEC9?style=for-the-badge&logo=android&logoColor=0F1020" alt="Android API 21-37" />
  <img src="https://img.shields.io/badge/AGP-9.4.1-1B1D36?style=for-the-badge&logo=gradle&logoColor=00CEC9" alt="AGP 9.4.1" />
  <img src="https://img.shields.io/badge/Gradle-9.6.0-1B1D36?style=for-the-badge&logo=gradle&logoColor=6C5CE7" alt="Gradle 9.6.0" />
  <img src="https://img.shields.io/badge/Storage-SQLite%20(campus.db)-00CEC9?style=for-the-badge&logo=sqlite&logoColor=0F1020" alt="SQLite" />
  <img src="https://img.shields.io/badge/Dependencies-0%20External-6C5CE7?style=for-the-badge" alt="Zero Dependencies" />
  <img src="https://img.shields.io/badge/Debug%20APK-0.92%20MB-00CEC9?style=for-the-badge" alt="Debug APK 0.92 MB" />
  <img src="https://img.shields.io/badge/Submission-Dec%2021%2C%202026-1B1D36?style=for-the-badge" alt="Submission Date Dec 21, 2026" />
</p>

<!-- Quick Jump Navigation -->
<p>
  <a href="#-why-campuspro"><strong>Highlights</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-app-screens-showcase"><strong>Screens</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-custom-canvas-visualizations"><strong>Canvas Demo</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-system-architecture--data-flow"><strong>Architecture</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-database--local-storage"><strong>Database</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-build-specs--toolchain"><strong>Specs</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-quick-start--build-apk"><strong>Build APK</strong></a> &nbsp;&#8226;&nbsp;
  <a href="#-team--module-ownership"><strong>Team</strong></a>
</p>

</div>

<p align="center">
  <img src="./docs/assets/metrics-bar.svg" alt="CampusPro Verified Metrics: 12 Kotlin Files, 7 Screens, 4 SQLite Tables, 0 External Libs, 0.92 MB Debug APK, API 21-37 Support" width="100%" />
</p>

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## ✨ Why CampusPro?

**CampusPro** (`com.hassan.campuspro`) is a lightweight, offline-first Android app built for university students who want deadlines, 75%-rule attendance, GPA/CGPA tracking, and Pomodoro study sessions in one fast app — with **no accounts, no internet requirement, and zero third-party bloat**.

| Pillar | What Makes It Different |
| :--- | :--- |
| **Offline-First SQLite** | All tasks, subjects, courses, and focus sessions persist locally in `campus.db` via Android's built-in `SQLiteOpenHelper` with parameterized `?` queries and auto-closed `Cursor`s (`.use { }`). |
| **Zero External Libraries** | No `dependencies { }` block at all — compiles using only the Android framework and Kotlin stdlib, producing a **0.92 MB** (`962,485` bytes) debug APK. |
| **100% Programmatic Kotlin UI** | Zero XML files in `res/layout/`. Every screen inherits `BaseActivity` to share one dark theme palette (`#0F1020`, `#1B1D36`, `#6C5CE7`, `#00CEC9`, `#FF6B6B`), bottom navigation bar, and reusable card/button builders. |
| **Custom `Canvas` Charts** | `RingView` (animated 900 ms sweep via `ValueAnimator`) and `BarView` (7-day focus minutes bar chart) are drawn directly on `android.graphics.Canvas` in `Charts.kt`. |

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 📱 App Screens Showcase

> **Note:** No Android device or emulator was connected when this showcase was generated, so the cards below are **code-faithful animated SVG UI previews** built directly from each Activity's real view hierarchy, labels, hex colors, and bottom-bar tabs (`Home`, `Tasks`, `Attend`, `GPA`, `Focus`). Sample entries are illustrative only. Dropping real `.png` captures into [`docs/screenshots/`](./docs/screenshots/README.md) lets you swap them in anytime.

<div align="center">
<table>
  <tr>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-dashboard.svg" alt="DashboardActivity UI Preview" width="210" /><br />
      <strong>Home Dashboard</strong><br />
      <sub>Greeting, <code>RingView</code>, 4 KPI tiles, top 3 deadlines, 7-day <code>BarView</code> &amp; About/Team button</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-tasks.svg" alt="TasksActivity UI Preview" width="210" /><br />
      <strong>My Tasks</strong><br />
      <sub>Live <code>TextWatcher</code> search, <code>All | Pending | Done | Overdue</code> chips &amp; task cards</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-task-form.svg" alt="TaskFormActivity UI Preview" width="210" /><br />
      <strong>New / Edit Task</strong><br />
      <sub><code>DatePickerDialog</code>, priority <code>Spinner</code>, rotation-safe IDs &amp; validation (no bottom bar)</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-task-detail.svg" alt="TaskDetailActivity UI Preview" width="210" /><br />
      <strong>Task Details</strong><br />
      <sub>Toggle complete, Edit, <code>ACTION_SEND</code> share &amp; confirmed Delete (no bottom bar)</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-attendance.svg" alt="AttendanceActivity UI Preview" width="210" /><br />
      <strong>Attendance Tracker</strong><br />
      <sub>75%-rule <code>ProgressBar</code> (Teal/Red), advice text, Present/Absent &amp; long-press delete</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-gpa.svg" alt="GpaActivity UI Preview" width="210" /><br />
      <strong>GPA &amp; CGPA Calculator</strong><br />
      <sub>Semester GPA <code>RingView</code>, 1&#8211;4 credit &amp; grade spinners, tap-to-remove &amp; saved CGPA</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-focus.svg" alt="FocusActivity UI Preview" width="210" /><br />
      <strong>Focus Timer</strong><br />
      <sub>End-timestamp Pomodoro timer: <code>25/45/60 min</code> idle &harr; <code>Give up</code> running</sub>
    </td>
    <td align="center" width="25%">
      <img src="./docs/assets/screens/screen-team-dialog.svg" alt="About CampusPro Team AlertDialog UI Preview" width="210" /><br />
      <strong>About / Team Dialog</strong><br />
      <sub><code>AlertDialog</code> on Dashboard listing CampusPro &amp; all 3 group members + roll numbers</sub>
    </td>
  </tr>
</table>
</div>

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 🎨 Custom Canvas Visualizations

Both charts in [`Charts.kt`](./app/src/main/java/com/hassan/campuspro/Charts.kt) extend `android.view.View` and override `onDraw(canvas: Canvas)` with zero third-party charting dependencies:

<p align="center">
  <img src="./docs/assets/canvas-demo.svg" alt="Animated replica of RingView and BarView custom Canvas views from Charts.kt" width="100%" />
</p>

- **`RingView`** — Draws a `#2C2E4A` track circle and a rounded-cap `#00CEC9` arc starting at `-90°` (12 o'clock). `show(..., animate = true)` animates `progress` from `0f` to target over **900 ms** via `ValueAnimator`, calling `invalidate()` each frame. Reused on **Home**, **GPA**, and **Focus**.
- **`BarView`** — Computes dynamic bar heights against `maxOf(values.maxOrNull() ?: 0, 1)` so empty weeks never divide by zero. Draws `#6C5CE7` bars with white minute values above and `#A4A7C6` day-of-month labels below.

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 🏗 System Architecture &amp; Data Flow

All 7 Activities inherit from `BaseActivity`, which opens/closes `Database` across `onCreate()` / `onDestroy()`, renders the shared scrolling layout + optional 5-tab bottom bar (`FLAG_ACTIVITY_CLEAR_TOP`), and delegates pure math/date logic to `Rules.kt` (no Android imports).

<p align="center">
  <img src="./docs/assets/architecture-flow.svg" alt="CampusPro animated system architecture and data flow diagram" width="100%" />
</p>

- **Pure business rules (`Rules.kt`)** stay completely free of Android APIs: UTC-safe `SimpleDateFormat` date shifting/diffing, task filtering, integer 75%-rule checks (`present * 4 >= (present + absent) * 3`), and weighted GPA/CGPA formulas using `sumOf`.
- **Resilient Focus Timer (`FocusActivity.kt`)** stores the target end timestamp (`System.currentTimeMillis() + minutes * 60000L`) in `SharedPreferences("focus")`, cancels `CountDownTimer` in `onPause()`, and resumes or completes accurately in `onResume()`.

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 🗄 Database &amp; Local Storage

<p align="center">
  <img src="./docs/assets/database-erd.svg" alt="CampusPro SQLite campus.db schema and SharedPreferences diagram" width="100%" />
</p>

<details>
  <summary><strong>Click to expand exact SQLite schema &amp; SharedPreferences keys</strong></summary>
  <br />

  ### SQLite Database — `campus.db` (Version `1`, via `Database.kt`)

  | Table | Columns &amp; SQLite Types | Query / Behavior |
  | :--- | :--- | :--- |
  | `tasks` | `id INTEGER PRIMARY KEY AUTOINCREMENT`, `title TEXT`, `subject TEXT`, `due_date TEXT`, `priority TEXT`, `notes TEXT`, `is_done INTEGER` | `ORDER BY is_done, due_date`; `is_done` stored as `0`/`1` |
  | `subjects` | `id INTEGER PRIMARY KEY AUTOINCREMENT`, `name TEXT`, `present INTEGER`, `absent INTEGER` | `ORDER BY name`; mapped to `Subject` |
  | `courses` | `id INTEGER PRIMARY KEY AUTOINCREMENT`, `name TEXT`, `credits INTEGER`, `grade TEXT` | `ORDER BY id`; mapped to `Course` |
  | `sessions` | `id INTEGER PRIMARY KEY AUTOINCREMENT`, `date TEXT`, `minutes INTEGER` | `SELECT TOTAL(minutes) FROM sessions WHERE date = ?` (returns `0` when empty) |

  ### `SharedPreferences` Keys

  | Prefs File | Key | Type | Used By | Purpose |
  | :--- | :--- | :--- | :--- | :--- |
  | `"gpa"` | `cgpa` | `String` | `GpaActivity.kt` | Remembers previous cumulative GPA |
  | `"gpa"` | `credits` | `String` | `GpaActivity.kt` | Remembers previous credit hours |
  | `"focus"` | `end` | `Long` | `FocusActivity.kt` | Epoch ms end time of active timer (`0L` when idle) |
  | `"focus"` | `minutes` | `Int` | `FocusActivity.kt` | Chosen session length (`25`, `45`, or `60`; default `25`) |

</details>

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## ⚙ Build Specs &amp; Toolchain

| Specification | Value |
| :--- | :--- |
| **Package / Application ID** | `com.hassan.campuspro` |
| **Android Gradle Plugin (AGP)** | `9.4.1` |
| **Kotlin Support** | AGP built-in Kotlin (KGP `2.2.10` in cache) |
| **Gradle Wrapper** | `9.6.0-bin` (`gradlew` / `gradlew.bat`) |
| **Compile SDK** | `37` (`android-37.0`) |
| **Target SDK** | `34` (avoids unintended Android 15+ edge-to-edge overlap) |
| **Min SDK** | `21` (Android 5.0+ — native Material theme &amp; vector icons) |
| **Java Compatibility** | `JavaVersion.VERSION_17` |
| **External Dependencies** | None (zero libraries in `app/build.gradle`) |
| **Debug APK Output** | `app/build/outputs/apk/debug/app-debug.apk` (`962,485` bytes / `0.92 MB`) |

<details>
  <summary><strong>Click to expand project structure &amp; complete file-by-file map (12 .kt, 4 .xml, 3 .gradle)</strong></summary>
  <br />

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
  │   ├── assets/                 # Animated showcase & UI preview SVGs
  │   ├── screenshots/            # Drop real .png captures here anytime
  │   ├── CampusPro_Report.html   # Print-ready A4 project report
  │   └── VIVA_NOTES.md           # Team file split & 15 viva Q&As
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

  | File | Type | Responsibility |
  | :--- | :--- | :--- |
  | `Models.kt` | Kotlin | `Task`, `Subject`, and `Course` data classes matching SQLite tables |
  | `Database.kt` | Kotlin | `SQLiteOpenHelper` (`campus.db` v1) CRUD, `read()`, `save()`, `delete()`, `minutesOn()` |
  | `Rules.kt` | Kotlin | Pure Kotlin UTC date math, filtering, 75% attendance rules, GPA/CGPA (`sumOf`) |
  | `BaseActivity.kt` | Kotlin | Dark palette constants, `db` lifecycle, scrolling `page()`, 5-tab bar, UI builders |
  | `Charts.kt` | Kotlin | Custom `Canvas` `RingView` (`ValueAnimator`) &amp; 7-day `BarView` (`maxOrNull()`) |
  | `DashboardActivity.kt` | Kotlin | Launcher Home screen rebuilt in `onResume()` + **About / Team** `AlertDialog` |
  | `TasksActivity.kt` | Kotlin | Searchable/filterable task list with rotation-safe filter chip state |
  | `TaskFormActivity.kt` | Kotlin | Add/edit task form with `DatePickerDialog`, priority spinner &amp; manual IDs (`1–4`) |
  | `TaskDetailActivity.kt` | Kotlin | Complete/pending toggle, Edit, `ACTION_SEND` share &amp; confirmed Delete |
  | `AttendanceActivity.kt` | Kotlin | Subject list, Teal/Red 75% progress bar, Present/Absent &amp; long-press delete |
  | `GpaActivity.kt` | Kotlin | Semester GPA ring, course add/tap-to-remove &amp; saved expected CGPA |
  | `FocusActivity.kt` | Kotlin | End-timestamp Pomodoro timer (`25/45/60 min`), `FLAG_KEEP_SCREEN_ON`, SQLite log |
  | `AndroidManifest.xml` | XML | App metadata, launcher `.DashboardActivity` &amp; 6 internal Activities |
  | `ic_launcher.xml` | XML | 48×48dp purple circle + white checkmark vector icon (API 21+) |
  | `strings.xml` | XML | `app_name` = `Campus Pro` |
  | `styles.xml` | XML | `AppTheme` (`android:Theme.Material.NoActionBar`, `#6C5CE7` / `#00CEC9`) |
  | `build.gradle` | Gradle | Root config applying AGP `9.4.1` (`apply false`) |
  | `settings.gradle` | Gradle | Repositories &amp; `include ':app'` |
  | `app/build.gradle` | Gradle | `compileSdk 37`, `targetSdk 34`, `minSdk 21`, Java `17`, zero dependencies |

</details>

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 🚀 Quick Start / Build APK

> **Gradle project root:** `CampusPro/` (inside the extracted repository folder).

### Prerequisites
- Android SDK with platform **`android-37.0`** and build-tools **`36.0.0`**
- JDK **`17`–`25`** (tested with Temurin JDK 25 / Android Studio JBR 25)
- Local `local.properties` in `CampusPro/` (ignored by Git):
  ```properties
  sdk.dir=C\:\\Users\\<YourUser>\\AppData\\Local\\Android\\Sdk
  ```

### Option 1 — Build Shareable Debug APK (PowerShell / CLI)
```powershell
cd CampusPro
.\gradlew.bat :app:assembleDebug
```
*(On macOS / Linux: `./gradlew :app:assembleDebug`)*

Output APK:
```text
app/build/outputs/apk/debug/app-debug.apk
```

### Option 2 — Android Studio
1. Open the **`CampusPro/`** folder in Android Studio.
2. Let Gradle sync (uses the bundled Gradle `9.6.0` wrapper).
3. Use **`Build → Build Bundle(s) / APK(s) → Build APK(s)`** (or run `.\gradlew.bat :app:assembleDebug`).

> **Tip:** Clicking **Run ▶** in Android Studio produces an IDE-deployed **`testOnly`** build that may refuse manual sideloading. Always share the APK built by **`.\gradlew.bat :app:assembleDebug`** for installing directly on another phone.

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 📚 Documentation &amp; Viva Resources

- **[`docs/CampusPro_Report.html`](./docs/CampusPro_Report.html)** — Print-ready A4 project report (cover page, overview, architecture diagram, schema, screen documentation, file-by-file excerpts, testing checklist &amp; build guide). Open in Chrome/Edge → **Ctrl+P → Save as PDF**.
- **[`docs/VIVA_NOTES.md`](./docs/VIVA_NOTES.md)** — Fair 4-file-per-member split of all 12 `.kt` files plus 15 code-specific viva questions and answers.

<details>
  <summary><strong>Click to expand Testing Checklist &amp; Known Minor Notes</strong></summary>
  <br />

  ### Manual Testing Checklist
  - [ ] **Dashboard:** Greeting, completion ring, 4 KPI tiles, top 3 deadlines, 7-day bar chart, and **About / Team** dialog showing all 3 roll numbers.
  - [ ] **Add Task:** Empty submission triggers validation `Toast`; valid task persists across app restart.
  - [ ] **Search &amp; Filter:** Live search matches title/subject; `All | Pending | Done | Overdue` chips filter properly and survive rotation.
  - [ ] **Task Detail:** Toggle complete/pending, edit fields, share via system chooser (`ACTION_SEND`), delete with confirmation.
  - [ ] **Attendance:** 3 Present + 1 Absent = `75%` Teal (`Safe: you can miss 0 more`); add 1 Absent = `60%` Red (`Warning: attend the next 3`); long-press deletes.
  - [ ] **GPA &amp; CGPA:** Verify weighted GPA (e.g., 3 cr `A` + 3 cr `B` = `3.50`); verify previous CGPA/credits persist via `SharedPreferences("gpa")`; tap removes course.
  - [ ] **Focus Timer:** Start `25 min`, leave screen or rotate, return and verify countdown accuracy + `FLAG_KEEP_SCREEN_ON`; test `Give up` and completion logging.

  ### Known Minor Notes (Honest Code Audit)
  - **Single-tap course deletion:** In `GpaActivity.kt`, tapping a course card deletes it immediately without a confirmation dialog.
  - **Deprecated API warning:** `BaseActivity.kt:82` uses `overridePendingTransition(0, 0)` (non-blocking deprecation warning in Java / API 34+).
  - **Nullable parse warning:** `Rules.kt:27-30` accesses `.time` directly on `SimpleDateFormat.parse(...)` (safe for UI-generated `yyyy-MM-dd` strings, non-blocking).
  - **Unit tests not added yet:** `Rules.kt` has zero Android imports and is structured for isolated unit testing, though `app/src/test/` is not populated yet.
  - **Minor UX notes:** `TaskFormActivity.pickDate()` initializes the calendar to today when editing; `GpaActivity` validates `cgpa > 4` but not negative inputs; `Database.onUpgrade()` is empty at schema v1.

</details>

<img src="./docs/assets/divider-pulse.svg" alt="" width="100%" />

## 👥 Team &amp; Module Ownership

Ownership matches [`docs/VIVA_NOTES.md`](./docs/VIVA_NOTES.md) — 12 Kotlin files split equally (**4 files per member**):

<div align="center">
<table>
  <tr>
    <th align="center">Member</th>
    <th align="center">Roll Number</th>
    <th align="left">Owned Module &amp; Assigned Kotlin Files (4 Each)</th>
  </tr>
  <tr>
    <td align="center" width="24%">
      <a href="https://github.com/mhassanabbas">
        <img src="https://github.com/mhassanabbas.png?size=80" width="64" height="64" alt="Makhdoom Hassan Abbas" /><br />
        <strong>Makhdoom Hassan Abbas</strong>
      </a><br />
      <sub><code>@mhassanabbas</code></sub>
    </td>
    <td align="center" width="22%"><code>1122/FOC/BSIT/F23</code></td>
    <td align="left">
      <strong>Core Architecture, Charts &amp; Dashboard</strong><br />
      <code>BaseActivity.kt</code> &bull; <code>DashboardActivity.kt</code> &bull; <code>Charts.kt</code> &bull; <code>Models.kt</code>
    </td>
  </tr>
  <tr>
    <td align="center" width="24%">
      <a href="https://github.com/abdullahbsit1112">
        <img src="https://github.com/abdullahbsit1112.png?size=80" width="64" height="64" alt="Abdullah Ijaz" /><br />
        <strong>Abdullah Ijaz</strong>
      </a><br />
      <sub><code>@abdullahbsit1112</code></sub>
    </td>
    <td align="center" width="22%"><code>1112/FOC/BSIT/F23</code></td>
    <td align="left">
      <strong>Task Management &amp; Business Rules</strong><br />
      <code>TasksActivity.kt</code> &bull; <code>TaskFormActivity.kt</code> &bull; <code>TaskDetailActivity.kt</code> &bull; <code>Rules.kt</code>
    </td>
  </tr>
  <tr>
    <td align="center" width="24%">
      <a href="https://github.com/sardarfahadali18-wq">
        <img src="https://github.com/sardarfahadali18-wq.png?size=80" width="64" height="64" alt="Sardar Fahad Ali" /><br />
        <strong>Sardar Fahad Ali</strong>
      </a><br />
      <sub><code>@sardarfahadali18-wq</code></sub>
    </td>
    <td align="center" width="22%"><code>1165/FOC/BSIT/F23</code></td>
    <td align="left">
      <strong>Database, Attendance, GPA &amp; Focus Timer</strong><br />
      <code>Database.kt</code> &bull; <code>AttendanceActivity.kt</code> &bull; <code>GpaActivity.kt</code> &bull; <code>FocusActivity.kt</code>
    </td>
  </tr>
</table>
</div>

<br />

<p align="center">
  <img src="./docs/assets/footer-wave.svg" alt="Built with pure Kotlin — CampusPro 2026" width="100%" />
</p>
