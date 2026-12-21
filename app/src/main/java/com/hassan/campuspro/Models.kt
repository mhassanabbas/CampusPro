package com.hassan.campuspro

// Each class matches one database table
data class Task(
    val id: Long = 0,
    val title: String,
    val subject: String,
    val dueDate: String,          // yyyy-MM-dd
    val priority: String,         // High, Medium, Low
    val notes: String = "",
    val isDone: Boolean = false
)

data class Subject(val id: Long = 0, val name: String, val present: Int = 0, val absent: Int = 0)

data class Course(val id: Long = 0, val name: String, val credits: Int, val grade: String)
