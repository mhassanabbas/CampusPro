package com.hassan.campuspro

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class Database(context: Context) : SQLiteOpenHelper(context, "campus.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE tasks (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, subject TEXT, due_date TEXT, priority TEXT, notes TEXT, is_done INTEGER)")
        db.execSQL("CREATE TABLE subjects (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, present INTEGER, absent INTEGER)")
        db.execSQL("CREATE TABLE courses (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, credits INTEGER, grade TEXT)")
        db.execSQL("CREATE TABLE sessions (id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, minutes INTEGER)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}

    // Reads every row of a query and turns each into an object
    private fun <T> read(sql: String, vararg args: String, row: (Cursor) -> T): List<T> {
        val list = mutableListOf<T>()
        readableDatabase.rawQuery(sql, args).use { c ->
            while (c.moveToNext()) list.add(row(c))
        }
        return list
    }

    // id 0 means new row (insert), otherwise update
    private fun save(table: String, id: Long, values: ContentValues) {
        if (id == 0L) writableDatabase.insert(table, null, values)
        else writableDatabase.update(table, values, "id = ?", arrayOf(id.toString()))
    }

    fun delete(table: String, id: Long) {
        writableDatabase.delete(table, "id = ?", arrayOf(id.toString()))
    }

    // ---------- Tasks ----------
    private fun toTask(c: Cursor) = Task(c.getLong(0), c.getString(1), c.getString(2),
        c.getString(3), c.getString(4), c.getString(5), c.getInt(6) == 1)

    fun tasks(): List<Task> =
        read("SELECT * FROM tasks ORDER BY is_done, due_date") { toTask(it) }

    fun task(id: Long): Task? =
        read("SELECT * FROM tasks WHERE id = ?", id.toString()) { toTask(it) }.firstOrNull()

    fun saveTask(t: Task) {
        val v = ContentValues()
        v.put("title", t.title)
        v.put("subject", t.subject)
        v.put("due_date", t.dueDate)
        v.put("priority", t.priority)
        v.put("notes", t.notes)
        v.put("is_done", if (t.isDone) 1 else 0)
        save("tasks", t.id, v)
    }

    // ---------- Attendance ----------
    fun subjects(): List<Subject> = read("SELECT * FROM subjects ORDER BY name") {
        Subject(it.getLong(0), it.getString(1), it.getInt(2), it.getInt(3))
    }

    fun saveSubject(s: Subject) {
        val v = ContentValues()
        v.put("name", s.name)
        v.put("present", s.present)
        v.put("absent", s.absent)
        save("subjects", s.id, v)
    }

    // ---------- GPA ----------
    fun courses(): List<Course> = read("SELECT * FROM courses ORDER BY id") {
        Course(it.getLong(0), it.getString(1), it.getInt(2), it.getString(3))
    }

    fun saveCourse(c: Course) {
        val v = ContentValues()
        v.put("name", c.name)
        v.put("credits", c.credits)
        v.put("grade", c.grade)
        save("courses", c.id, v)
    }

    // ---------- Focus sessions ----------
    fun addSession(date: String, minutes: Int) {
        val v = ContentValues()
        v.put("date", date)
        v.put("minutes", minutes)
        save("sessions", 0, v)
    }

    fun minutesOn(date: String): Int =
        read("SELECT TOTAL(minutes) FROM sessions WHERE date = ?", date) { it.getInt(0) }.first()
}
