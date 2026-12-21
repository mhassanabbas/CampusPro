package com.hassan.campuspro

import android.app.AlertDialog
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// Home screen: the whole semester at a glance
class DashboardActivity : BaseActivity() {

    // Built in onResume so the numbers are always up to date
    override fun onResume() {
        super.onResume()
        val screen = page(greeting(), 0)
        val today = Rules.today()
        val tasks = db.tasks()
        val done = tasks.count { it.isDone }

        val ring = RingView(this)
        screen.add(ring, dp(190))
        ring.show(Rules.percent(done, tasks.size) / 100f,
            "${Rules.percent(done, tasks.size)}%", "tasks completed")

        val subjects = db.subjects()
        val present = subjects.sumOf { it.present }
        val total = present + subjects.sumOf { it.absent }
        val attendance = if (total == 0) "--" else "${Rules.percent(present, total)}%"
        val courses = db.courses()
        val gpa = if (courses.isEmpty()) "--" else String.format(Locale.US, "%.2f", Rules.gpa(courses))

        screen.add(side(tile("Pending", "${tasks.size - done}"),
            tile("Overdue", "${tasks.count { Rules.isOverdue(it, today) }}")))
        screen.add(side(tile("Attendance", attendance), tile("Semester GPA", gpa)), top = 8)

        screen.add(text("Next deadlines", 18, WHITE, true), top = 22)
        val next = tasks.filter { !it.isDone }.take(3)
        if (next.isEmpty()) screen.add(text("Nothing pending. Add a task from the Tasks tab.", 14, SOFT))
        for (task in next) screen.add(taskCard(task))

        screen.add(text("Focus minutes, last 7 days", 18, WHITE, true), top = 22)
        val days = (-6..0).map { Rules.shift(today, it) }
        val box = card()
        box.add(BarView(this, days.map { db.minutesOn(it) }, days.map { it.substring(8) }), dp(140), 0)
        screen.add(box)

        screen.add(button("About / Team", CARD) { showAboutDialog() }, top = 20)
    }

    private fun showAboutDialog() {
        AlertDialog.Builder(this)
            .setTitle("About CampusPro")
            .setMessage(
                "App: CampusPro (Android Kotlin, offline SQLite)\n\n" +
                "Group Members:\n" +
                "1. Makhdoom Hassan Abbas — 1122/FOC/BSIT/F23\n" +
                "2. Abdullah Ijaz — 1112/FOC/BSIT/F23\n" +
                "3. Sardar Fahad Ali — 1165/FOC/BSIT/F23"
            )
            .setPositiveButton("Close", null)
            .show()
    }

    private fun tile(label: String, value: String) = card().apply {
        addView(text(value, 24, TEAL, true))
        addView(text(label, 12, SOFT))
    }

    private fun greeting(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val words = when {
            hour < 12 -> "Good morning"
            hour < 17 -> "Good afternoon"
            else -> "Good evening"
        }
        return "$words 👋\n" + SimpleDateFormat("d MMMM", Locale.US).format(java.util.Date())
    }
}
