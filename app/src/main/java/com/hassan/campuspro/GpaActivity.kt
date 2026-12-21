package com.hassan.campuspro

import android.content.Context
import android.os.Bundle
import android.text.InputType
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import java.util.Locale

// Semester GPA and expected CGPA
class GpaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        show()
    }

    private fun two(value: Double) = String.format(Locale.US, "%.2f", value)

    private fun show() {
        val screen = page("GPA Calculator", 3)
        val courses = db.courses()

        val ring = RingView(this)
        screen.add(ring, dp(180))
        ring.show((Rules.gpa(courses) / 4).toFloat(), two(Rules.gpa(courses)), "semester GPA")

        val name = input("Course name")
        val credits = spinner(listOf("1 credit", "2 credits", "3 credits", "4 credits"))
        credits.setSelection(2)
        val grade = spinner(Rules.GRADES)
        screen.add(name)
        screen.add(side(credits, grade))
        screen.add(button("Add course") {
            val value = name.text.toString().trim()
            if (value.isEmpty()) {
                Toast.makeText(this, "Enter the course name", Toast.LENGTH_SHORT).show()
            } else {
                db.saveCourse(Course(0, value, credits.selectedItemPosition + 1,
                    Rules.GRADES[grade.selectedItemPosition]))
                show()
            }
        })

        for (course in courses) {
            val box = card()
            box.add(text("${course.name}   ${course.grade}", 16, WHITE, true), top = 0)
            box.add(text("${course.credits} credit hours  •  tap to remove", 12, SOFT), top = 2)
            box.setOnClickListener {
                db.delete("courses", course.id)
                show()
            }
            screen.add(box)
        }

        // SharedPreferences remembers small values such as the old CGPA
        val prefs = getSharedPreferences("gpa", Context.MODE_PRIVATE)
        val number = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        val oldCgpa = input("Previous CGPA (0 to 4)", number)
        val oldCredits = input("Previous credit hours", InputType.TYPE_CLASS_NUMBER)
        oldCgpa.setText(prefs.getString("cgpa", ""))
        oldCredits.setText(prefs.getString("credits", ""))
        val result = text("", 18, TEAL, true)

        screen.add(text("Expected CGPA", 18, WHITE, true), top = 22)
        screen.add(oldCgpa)
        screen.add(oldCredits)
        screen.add(button("Calculate CGPA", TEAL) {
            val cgpa = oldCgpa.text.toString().toDoubleOrNull()
            val hours = oldCredits.text.toString().toIntOrNull()
            if (cgpa == null || hours == null || cgpa > 4) {
                result.text = "Enter a valid CGPA and credit hours"
            } else {
                prefs.edit().putString("cgpa", cgpa.toString()).putString("credits", hours.toString()).apply()
                result.text = "Your CGPA will be ${two(Rules.cgpa(cgpa, hours, courses))}"
            }
        })
        screen.add(result)
    }

    private fun spinner(items: List<String>): Spinner {
        val view = Spinner(this)
        view.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, items)
        return view
    }
}
