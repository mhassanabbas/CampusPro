package com.hassan.campuspro

import android.app.AlertDialog
import android.content.Intent

// One task: complete, edit, share or delete
class TaskDetailActivity : BaseActivity() {

    override fun onResume() {
        super.onResume()
        show()
    }

    private fun show() {
        val task = db.task(intent.getLongExtra("id", 0))
        if (task == null) {
            finish()
            return
        }
        val screen = page("Task Details")
        val box = card()
        box.add(text(task.title, 22, WHITE, true), top = 0)
        box.add(text("Subject: ${task.subject}\nDue: ${task.dueDate}\nPriority: ${task.priority}", 15, SOFT))
        box.add(text(Rules.dueText(task, Rules.today()), 15, TEAL, true))
        if (task.notes.isNotEmpty()) box.add(text(task.notes))
        screen.add(box)

        screen.add(button(if (task.isDone) "Mark as pending" else "Mark as completed", TEAL) {
            db.saveTask(task.copy(isDone = !task.isDone))
            show()
        })
        screen.add(button("Edit") {
            startActivity(Intent(this, TaskFormActivity::class.java).putExtra("id", task.id))
        })
        screen.add(button("Share with group", CARD) {
            val send = Intent(Intent.ACTION_SEND)
            send.type = "text/plain"
            send.putExtra(Intent.EXTRA_TEXT, "${task.title} (${task.subject}) is due on ${task.dueDate}")
            startActivity(Intent.createChooser(send, "Share task"))
        })
        screen.add(button("Delete", RED) {
            AlertDialog.Builder(this)
                .setTitle("Delete this task?")
                .setPositiveButton("Delete") { _, _ ->
                    db.delete("tasks", task.id)
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        })
    }
}
