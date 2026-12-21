# CampusPro — Viva Preparation Notes

**Project:** CampusPro (`com.hassan.campuspro`)  
**Stack:** Android Kotlin, `SQLiteOpenHelper`, Programmatic UI, Zero External Dependencies  
**Date:** December 21, 2026

---

## 1. Fair File Split Across the 3 Group Members (12 `.kt` Files → 4 Each)

### Member 1: Makhdoom Hassan Abbas (`1122/FOC/BSIT/F23`)
**Module:** Core Architecture, UI System, Charts & Home Dashboard

1. **`Models.kt`**
   - Defines 3 Kotlin `data class` models matching SQLite tables 1-to-1: `Task`, `Subject`, and `Course`.
   - Uses default parameter values (e.g., `id: Long = 0`, `notes: String = ""`, `isDone: Boolean = false`) so new records use `id = 0` to signal an `INSERT`.
   - `data class` automatically generates `.copy()`, which we use in `TaskDetailActivity` and `AttendanceActivity` for clean immutable updates.

2. **`BaseActivity.kt`**
   - Abstract parent class extending `android.app.Activity` directly (no AndroidX/AppCompat dependency).
   - Stores the dark theme hex palette (`BG`, `CARD`, `PURPLE`, `TEAL`, `RED`, `SOFT`, `WHITE`) and opens/closes `Database` in `onCreate()` / `onDestroy()`.
   - Provides `page(title, tab)` which builds a scrolling `ScrollView` + optional 5-tab bottom navigation bar (`Home`, `Tasks`, `Attend`, `GPA`, `Focus`).
   - Supplies reusable programmatic UI builders (`dp`, `rounded`, `column`, `row`, `text`, `button`, `input`, `card`, `LinearLayout.add`, `side`, and `taskCard`).
   - Bottom navigation uses `Intent.FLAG_ACTIVITY_CLEAR_TOP` and calls `finish()` when switching away from non-Home tabs so the back stack stays clean.

3. **`Charts.kt`**
   - Contains two custom `View` subclasses drawn directly on Android's `Canvas` (no charting library needed).
   - **`RingView`**: Draws a background track arc and a foreground progress arc starting at `-90°` (12 o'clock) with rounded caps, plus centered label and caption text. Smoothly animates from `0f` to `value` over 900 ms using `ValueAnimator`.
   - **`BarView`**: Draws 7 proportional vertical bars for the last 7 days' focus minutes, computing the max with `maxOf(values.maxOrNull() ?: 0, 1)` so an all-zero week never divides by zero.

4. **`DashboardActivity.kt`**
   - Launcher screen (tab `0`). Builds its UI in `onResume()` so dashboard metrics are always fresh whenever you return from another screen.
   - Displays time-of-day greeting + date, animated task completion `RingView`, 4 summary tiles (`Pending`, `Overdue`, `Attendance`, `Semester GPA`), up to 3 upcoming pending tasks, and a 7-day focus `BarView`.
   - Includes the **About / Team** button at the bottom that opens an `AlertDialog` showing the app summary and all 3 group members with roll numbers.

---

### Member 2: Abdullah Ijaz (`1112/FOC/BSIT/F23`)
**Module:** Task Management & Business Logic Rules

1. **`TasksActivity.kt`**
   - Task list screen (tab `1`) with a `+ New task` button, live search box (`TextWatcher`), 4 filter chips (`All`, `Pending`, `Done`, `Overdue`), and clickable `taskCard` items.
   - Preserves the selected `filter` across screen rotations using `onSaveInstanceState(outState)`.
   - Re-queries and refreshes the list in `onResume()` so newly created, edited, completed, or deleted tasks show up immediately.

2. **`TaskFormActivity.kt`**
   - Dual-purpose **Add / Edit** screen (no bottom bar). Checks `intent.getLongExtra("id", 0)`—if a matching task exists, it pre-fills all fields and shows `"Edit Task"`; otherwise `"New Task"`.
   - Uses `DatePickerDialog` to format dates consistently as `yyyy-MM-dd` (`Locale.US`), a `Spinner` for priority (`High`, `Medium`, `Low`), and validates that title, subject, and due date are non-empty before saving.
   - Assigns explicit view IDs (`1`–`4`) to inputs/spinner so Android preserves typed text on rotation, and saves `dueDate` in `onSaveInstanceState`.

3. **`TaskDetailActivity.kt`**
   - Single-task detail screen (no bottom bar). Rebuilt in `onResume()`; if the task no longer exists in SQLite, it calls `finish()`.
   - Provides 4 actions:
     1. Toggle completed/pending (`db.saveTask(task.copy(isDone = !task.isDone))`)
     2. Edit (opens `TaskFormActivity` with `putExtra("id", task.id)`)
     3. Share with group (`Intent.ACTION_SEND`, MIME type `text/plain` via `Intent.createChooser`)
     4. Delete (with `AlertDialog` confirmation before calling `db.delete("tasks", task.id)`).

4. **`Rules.kt`**
   - Pure Kotlin `object` containing **zero Android imports**, keeping all calculation logic isolated and easy to unit-test later.
   - Date helpers (`today`, `shift`, `daysLeft`, `dueText`, `isOverdue`) with UTC `SimpleDateFormat` parsing so date subtraction is immune to daylight saving time (DST) shifts.
   - Task filtering (`filter`), attendance math (`percent`, `canMiss`, `mustAttend`, `attendanceAdvice` enforcing the 75% rule), and GPA/CGPA weighted formulas (`points`, `gpa`, `cgpa` using `sumOf`).

---

### Member 3: Sardar Fahad Ali (`1165/FOC/BSIT/F23`)
**Module:** SQLite Persistence, Attendance, GPA Calculator & Focus Timer

1. **`Database.kt`**
   - Extends `SQLiteOpenHelper(context, "campus.db", null, 1)`.
   - Creates 4 tables in `onCreate()`: `tasks`, `subjects`, `courses`, and `sessions`.
   - Provides generic `read()` (using Kotlin `.use { }` to guarantee `Cursor` closure and prevent leaks) and `save()` (`id == 0L` inserts, otherwise updates by `id = ?`).
   - Uses parameterized queries (`?` placeholders) everywhere to prevent SQL injection and handle quotes safely.
   - `minutesOn(date)` uses SQLite's `TOTAL(minutes)` aggregate, which returns `0.0` instead of `NULL` when there are no sessions on that date.

2. **`AttendanceActivity.kt`**
   - Subject attendance tracker (tab `2`). Uses `+ Add subject` with an `AlertDialog` containing an `EditText`.
   - Shows each subject's percentage, horizontal `ProgressBar` tinted `TEAL` (≥ 75%) or `RED` (< 75%), present/absent counts, advice string from `Rules.attendanceAdvice()`, and `+1` `Present` / `Absent` buttons.
   - Uses exact integer cross-multiplication `s.present * 4 >= (s.present + s.absent) * 3` to avoid floating-point rounding bugs at exactly 75%.
   - Long-pressing a subject card opens a delete confirmation `AlertDialog`.

3. **`GpaActivity.kt`**
   - Semester GPA and expected CGPA screen (tab `3`). Displays a `RingView` scaled as `gpa / 4` (`0.0` to `4.0`).
   - Lets students add courses (name, `1–4` credits `Spinner`, grade `Spinner` from `Rules.GRADES` `A`–`F`). Tapping a course card deletes it immediately and recalculates GPA.
   - Persists previous CGPA and previous credit hours in `SharedPreferences("gpa")` so users don't have to re-type them each visit.

4. **`FocusActivity.kt`**
   - Pomodoro-style study timer (tab `4`) offering `25`, `45`, or `60` minute sessions with a large `RingView`.
   - Persists the **absolute end timestamp** (`end = System.currentTimeMillis() + minutes * 60000L`) and `minutes` in `SharedPreferences("focus")`.
   - Uses `FLAG_KEEP_SCREEN_ON` while a session is active, cancels `CountDownTimer` in `onPause()`, and resumes/completes cleanly in `onResume()`.
   - When finished, logs the session into SQLite via `db.addSession(Rules.today(), minutes)` and displays today's cumulative focus minutes.

---

## 2. 15 Likely Viva Questions & Answers (Tied to Our Code)

1. **Why did you use `SQLiteOpenHelper` instead of Room?**
   - Room requires extra Jetpack/annotation-processing dependencies (`room-runtime`, `room-compiler`, KSP/kapt). Because our schema is small and straightforward (4 tables in `campus.db` with simple CRUD), using Android's built-in `SQLiteOpenHelper` in `Database.kt` keeps the project dependency-free, fast to compile, easy to read, and very small in APK size (under 1 MB).

2. **Why is the UI built programmatically in Kotlin instead of XML files in `res/layout/`?**
   - Every screen shares the exact same dark card-based design defined once in `BaseActivity.kt` (`page`, `card`, `button`, `input`, `side`, `taskCard`). Building views in Kotlin lets us generate dynamic lists (tasks, subjects, courses, filter chips) directly with type safety and zero XML inflation or ViewBinding boilerplate.

3. **Why does `Rules.kt` set `TimeZone.getTimeZone("UTC")` in `formatter()`?**
   - If you subtract two local-time timestamps across a daylight saving time (DST) transition, a day can be 23 or 25 hours long instead of 24, causing integer division by `86400000L` to be off by 1 day. Parsing `yyyy-MM-dd` strings at UTC midnight guarantees every day is exactly `86,400,000` milliseconds. (`today()` formats the current local date string first, then `shift()`/`daysLeft()` parse both strings in UTC.)

4. **How does `FocusActivity` keep the timer accurate if the user rotates the phone or switches apps?**
   - Instead of saving remaining seconds every tick, `start(minutes)` saves the target **end timestamp** (`System.currentTimeMillis() + minutes * 60000L`) in `SharedPreferences("focus")`. In `onPause()`, the `CountDownTimer` is cancelled to avoid leaking. When `onResume()` runs, it computes `left = end - System.currentTimeMillis()`. If time remains, a new `CountDownTimer` resumes seamlessly; if `left <= 0`, it immediately calls `complete(minutes)` and records the session in SQLite.

5. **How do `RingView` and `BarView` draw and animate without any charting library?**
   - Both extend `android.view.View` and override `onDraw(canvas: Canvas)`. `RingView` draws two arcs with `Paint.Style.STROKE` (`-90°` start = top center), draws text with `Paint.Align.CENTER`, and animates `progress` from `0f` to the target using `ValueAnimator` (`duration = 900` ms), calling `invalidate()` each frame. `BarView` calculates each bar's proportional height against `maxOf(values.maxOrNull() ?: 0, 1)` and draws rectangles + labels directly on the canvas.

6. **Why did you set `minSdk 21`, `targetSdk 34`, and `compileSdk 37`?**
   - `compileSdk 37` matches the Android SDK platform (`android-37.0`) installed on our build machine so Gradle can compile the APK cleanly. `minSdk 21` (Android 5.0) is the minimum version supporting `android:Theme.Material.NoActionBar`, vector drawables (`ic_launcher.xml`), and `progressTintList`. `targetSdk 34` (Android 14) keeps standard non-edge-to-edge layout behavior so our existing scrolling pages aren't drawn behind system bars on Android 15+.

7. **How do you prevent SQL injection and cursor memory leaks in `Database.kt`?**
   - Every query passes user values through `?` bound parameters (`rawQuery(sql, args)`, `update(..., "id = ?", ...)`, `delete(..., "id = ?", ...)`) instead of string concatenation. Inside `read()`, `rawQuery(...).use { c -> ... }` automatically closes the `Cursor` even if an exception occurs.

8. **Why does `minutesOn()` use SQLite's `TOTAL(minutes)` instead of `SUM(minutes)`?**
   - On an empty result set (no focus sessions logged today), `SUM()` returns SQL `NULL`, whereas `TOTAL()` is guaranteed to return `0.0`. Reading `it.getInt(0)` safely gives `0`.

9. **How does `Database.save()` handle both creating a new row and updating an existing one?**
   - By convention in `Models.kt`, new objects default to `id = 0`. In `Database.save(table, id, values)`, `if (id == 0L)` executes `insert(...)`; otherwise it executes `update(...)` where `id = ?`.

10. **Why is the 75% attendance check written as `present * 4 >= (present + absent) * 3`?**
    - That is mathematically identical to `present / total >= 3 / 4` (75%), but avoids floating-point division rounding issues and avoids division-by-zero when `total == 0`.

11. **How are the `canMiss` and `mustAttend` formulas derived in `Rules.kt`?**
    - `canMiss`: Largest extra absences `x` where `present / (present + absent + x) >= 0.75` simplifies to `present * 100 / 75 - present - absent`, clamped at `0`.
    - `mustAttend`: Smallest consecutive presents `n` where `(present + n) / (present + absent + n) >= 0.75` simplifies to `4p + 4n >= 3p + 3a + 3n`, giving `n >= 3a - p`, clamped at `0`.

12. **Why did `TaskFormActivity.kt` assign manual IDs (`1`, `2`, `3`, `4`) to its inputs and spinner?**
    - Android only automatically saves and restores view state (like typed text or spinner selection) across configuration changes (rotation) for views that have a non-`-1` ID. Since programmatic views default to `View.NO_ID`, setting `title.id = 1`, etc., lets Android preserve form entries automatically, while `onSaveInstanceState` handles `dueDate`.

13. **How does `DashboardActivity` always show updated numbers after you edit a task or log attendance?**
    - It builds its entire UI inside `onResume()` instead of `onCreate()`. Whenever the user navigates back to Home (or taps the Home tab), `onResume()` re-queries SQLite for tasks, subjects, courses, and the last 7 days of focus sessions.

14. **How does bottom navigation prevent an endlessly growing back stack?**
    - In `BaseActivity.bottomBar()`, launching another tab sets `Intent.FLAG_ACTIVITY_CLEAR_TOP` and calls `finish()` when leaving any non-Home tab (`if (selected != 0) finish()`). That keeps `DashboardActivity` underneath so pressing Back from any tab returns cleanly to Home instead of cycling through previous tabs.

15. **Why did you use `sumOf` instead of `sumBy`/`sumByDouble` and `maxOrNull()` instead of `max()`?**
    - `sumBy` and `sumByDouble` were deprecated in Kotlin in favor of the unified `sumOf` function (`Rules.kt`, `DashboardActivity.kt`). In `Charts.kt`, `values.max()` returns non-null `Int` (throwing on an empty list) in modern Kotlin, so `values.maxOrNull() ?: 0` removes the redundant Elvis operator warning and safely handles empty input.
