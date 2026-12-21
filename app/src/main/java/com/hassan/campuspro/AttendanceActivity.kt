package com.hassan.campuspro

import android.app.AlertDialog
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.ProgressBar

// Attendance per subject with the 75% rule
class AttendanceActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        show()
    }

    private fun show() {
        val screen = page("Attendance", 2)
        screen.add(button("+  Add subject") { askName() })
        val subjects = db.subjects()
        if (subjects.isEmpty()) screen.add(text("Add your subjects, then mark each class.", 14, SOFT))

        for (s in subjects) {
            val percent = Rules.percent(s.present, s.present + s.absent)
            val safe = s.present * 4 >= (s.present + s.absent) * 3
            val box = card()
            box.add(text("${s.name}   $percent%", 18, WHITE, true), top = 0)
            val bar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal)
            bar.max = 100
            bar.progress = percent
            bar.progressTintList = ColorStateList.valueOf(Color.parseColor(if (safe) TEAL else RED))
            box.add(bar, top = 6)
            box.add(text("Present ${s.present}  •  Absent ${s.absent}", 13, SOFT), top = 2)
            box.add(text(Rules.attendanceAdvice(s), 13, if (safe) TEAL else RED, true), top = 2)
            box.add(side(
                button("Present", PURPLE) { update(s.copy(present = s.present + 1)) },
                button("Absent", RED) { update(s.copy(absent = s.absent + 1)) }
            ))
            // Long press removes the subject
            box.setOnLongClickListener {
                AlertDialog.Builder(this)
                    .setTitle("Delete ${s.name}?")
                    .setPositiveButton("Delete") { _, _ ->
                        db.delete("subjects", s.id)
                        show()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
                true
            }
            screen.add(box)
        }
        if (subjects.isNotEmpty()) screen.add(text("Hold a card to delete it.", 12, SOFT))
    }

    private fun update(subject: Subject) {
        db.saveSubject(subject)
        show()
    }

    private fun askName() {
        val name = android.widget.EditText(this)
        name.hint = "Subject name"
        AlertDialog.Builder(this)
            .setTitle("New subject")
            .setView(name)
            .setPositiveButton("Add") { _, _ ->
                val value = name.text.toString().trim()
                if (value.isNotEmpty()) update(Subject(name = value))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
