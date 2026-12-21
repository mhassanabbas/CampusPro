package com.hassan.campuspro

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// All calculations. No Android code here, so it can be tested alone.
object Rules {
    const val REQUIRED = 75   // minimum attendance percent

    val PRIORITIES = listOf("High", "Medium", "Low")
    val FILTERS = listOf("All", "Pending", "Done", "Overdue")
    val GRADES = listOf("A", "B+", "B", "C+", "C", "D+", "D", "F")
    private val POINTS = listOf(4.0, 3.5, 3.0, 2.5, 2.0, 1.5, 1.0, 0.0)

    private fun formatter(): SimpleDateFormat {
        val f = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        f.timeZone = TimeZone.getTimeZone("UTC")
        return f
    }

    fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    // Date that is "offset" days away from the given date
    fun shift(date: String, offset: Int): String =
        formatter().format(Date(formatter().parse(date).time + offset * 86400000L))

    fun daysLeft(due: String, today: String): Int =
        ((formatter().parse(due).time - formatter().parse(today).time) / 86400000L).toInt()

    fun dueText(task: Task, today: String): String {
        if (task.isDone) return "Completed"
        val days = daysLeft(task.dueDate, today)
        return when {
            days < 0 -> "Overdue by ${-days} day(s)"
            days == 0 -> "Due today"
            days == 1 -> "Due tomorrow"
            else -> "Due in $days days"
        }
    }

    fun isOverdue(task: Task, today: String) = !task.isDone && task.dueDate < today

    fun filter(tasks: List<Task>, filter: String, query: String, today: String): List<Task> =
        tasks.filter { t ->
            val matches = when (filter) {
                "Pending" -> !t.isDone
                "Done" -> t.isDone
                "Overdue" -> isOverdue(t, today)
                else -> true
            }
            matches && (t.title.contains(query.trim(), true) || t.subject.contains(query.trim(), true))
        }

    fun percent(part: Int, total: Int): Int = if (total == 0) 0 else part * 100 / total

    // How many more classes can be missed while staying at 75% or above
    fun canMiss(present: Int, absent: Int): Int =
        maxOf(0, present * 100 / REQUIRED - present - absent)

    // How many classes in a row are needed to get back to 75%
    // (present + n) / (total + n) >= 0.75  gives  n >= 3 * absent - present
    fun mustAttend(present: Int, absent: Int): Int = maxOf(0, 3 * absent - present)

    fun attendanceAdvice(s: Subject): String {
        val total = s.present + s.absent
        return when {
            total == 0 -> "No classes marked yet"
            s.present * 4 >= total * 3 ->
                "Safe: you can miss ${canMiss(s.present, s.absent)} more"
            else -> "Warning: attend the next ${mustAttend(s.present, s.absent)}"
        }
    }

    fun points(grade: String): Double = POINTS[GRADES.indexOf(grade)]

    // GPA = sum of (grade points x credit hours) / total credit hours
    fun gpa(courses: List<Course>): Double {
        val credits = courses.sumOf { it.credits }
        if (credits == 0) return 0.0
        return courses.sumOf { points(it.grade) * it.credits } / credits
    }

    // New CGPA after adding this semester to the old record
    fun cgpa(oldCgpa: Double, oldCredits: Int, courses: List<Course>): Double {
        val credits = oldCredits + courses.sumOf { it.credits }
        if (credits == 0) return 0.0
        return (oldCgpa * oldCredits + gpa(courses) * courses.sumOf { it.credits }) / credits
    }
}
