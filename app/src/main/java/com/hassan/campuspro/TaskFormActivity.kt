package com.hassan.campuspro

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.InputType
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import java.util.Calendar
import java.util.Locale

// Add a new task, or edit one when an id is passed in
class TaskFormActivity : BaseActivity() {

    private var dueDate = ""
    private lateinit var dateButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val old = db.task(intent.getLongExtra("id", 0))
        val screen = page(if (old == null) "New Task" else "Edit Task")

        // ids let Android keep the typed text when the phone is rotated
        val title = input("Title", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_SENTENCES)
        title.id = 1
        val subject = input("Subject")
        subject.id = 2
        val notes = input("Notes (optional)", InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE)
        notes.id = 3
        val priority = Spinner(this)
        priority.id = 4
        priority.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, Rules.PRIORITIES)
        priority.setSelection(1)

        title.setText(old?.title ?: "")
        subject.setText(old?.subject ?: "")
        notes.setText(old?.notes ?: "")
        if (old != null) priority.setSelection(Rules.PRIORITIES.indexOf(old.priority))
        dueDate = savedInstanceState?.getString("date") ?: old?.dueDate ?: ""

        dateButton = button(if (dueDate.isEmpty()) "Pick due date" else dueDate, CARD) { pickDate() }

        screen.add(title)
        screen.add(subject)
        screen.add(dateButton)
        screen.add(text("Priority", 13, SOFT))
        screen.add(priority, dp(48), 0)
        screen.add(notes)
        screen.add(button("Save task") {
            if (title.text.toString().trim().isEmpty() || subject.text.toString().trim().isEmpty() || dueDate.isEmpty()) {
                Toast.makeText(this, "Enter title, subject and due date", Toast.LENGTH_SHORT).show()
            } else {
                db.saveTask(Task(old?.id ?: 0, title.text.toString().trim(), subject.text.toString().trim(),
                    dueDate, Rules.PRIORITIES[priority.selectedItemPosition],
                    notes.text.toString().trim(), old?.isDone ?: false))
                finish()
            }
        }, top = 24)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("date", dueDate)
    }

    private fun pickDate() {
        val now = Calendar.getInstance()
        DatePickerDialog(this, DatePickerDialog.OnDateSetListener { _, year, month, day ->
            dueDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, day)
            dateButton.text = dueDate
        }, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH)).show()
    }
}
