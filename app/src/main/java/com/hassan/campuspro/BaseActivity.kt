package com.hassan.campuspro

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

const val BG = "#0F1020"
const val CARD = "#1B1D36"
const val PURPLE = "#6C5CE7"
const val TEAL = "#00CEC9"
const val RED = "#FF6B6B"
const val SOFT = "#A4A7C6"
const val WHITE = "#FFFFFF"

// Every screen extends this class, so all screens share the same design
abstract class BaseActivity : Activity() {

    protected lateinit var db: Database

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        db = Database(this)
    }

    override fun onDestroy() {
        db.close()
        super.onDestroy()
    }

    // dp keeps sizes the same on every phone
    fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    fun rounded(color: String, radius: Int = 16): GradientDrawable {
        val shape = GradientDrawable()
        shape.setColor(Color.parseColor(color))
        shape.setCornerRadius(dp(radius).toFloat())
        return shape
    }

    // Builds a screen: title, scrolling content and (optionally) the bottom bar
    fun page(title: String, tab: Int = -1): LinearLayout {
        val root = column(this)
        root.setBackgroundColor(Color.parseColor(BG))
        val content = column(this)
        content.setPadding(dp(16), dp(16), dp(16), dp(24))
        content.addView(text(title, 26, WHITE, true))
        val scroll = ScrollView(this)
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        if (tab >= 0) root.addView(bottomBar(tab))
        setContentView(root)
        return content
    }

    private fun bottomBar(selected: Int): View {
        val names = listOf("Home", "Tasks", "Attend", "GPA", "Focus")
        val screens = listOf(DashboardActivity::class.java, TasksActivity::class.java,
            AttendanceActivity::class.java, GpaActivity::class.java, FocusActivity::class.java)
        val bar = row(this)
        bar.setBackgroundColor(Color.parseColor(CARD))
        for (i in names.indices) {
            val item = text(names[i], 13, if (i == selected) TEAL else SOFT, i == selected)
            item.gravity = Gravity.CENTER
            item.setPadding(0, dp(16), 0, dp(16))
            item.setOnClickListener {
                if (i != selected) {
                    val intent = Intent(this, screens[i])
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    if (selected != 0) finish()   // Home stays underneath
                    overridePendingTransition(0, 0)
                }
            }
            bar.addView(item, LinearLayout.LayoutParams(0, -2, 1f))
        }
        return bar
    }

    fun column(context: Context): LinearLayout {
        val layout = LinearLayout(context)
        layout.orientation = LinearLayout.VERTICAL
        return layout
    }

    fun row(context: Context): LinearLayout = LinearLayout(context)

    fun text(value: String, size: Int = 15, color: String = WHITE, bold: Boolean = false): TextView {
        val view = TextView(this)
        view.text = value
        view.textSize = size.toFloat()
        view.setTextColor(Color.parseColor(color))
        if (bold) view.typeface = Typeface.DEFAULT_BOLD
        return view
    }

    fun button(label: String, color: String = PURPLE, action: () -> Unit): Button {
        val view = Button(this)
        view.text = label
        view.setTextColor(Color.WHITE)
        view.background = rounded(color, 12)
        view.stateListAnimator = null
        view.setOnClickListener { action() }
        return view
    }

    fun input(hint: String, type: Int = android.text.InputType.TYPE_CLASS_TEXT): EditText {
        val view = EditText(this)
        view.hint = hint
        view.inputType = type
        view.setTextColor(Color.WHITE)
        view.setHintTextColor(Color.parseColor(SOFT))
        return view
    }

    // A rounded box that holds other views
    fun card(color: String = CARD): LinearLayout {
        val box = column(this)
        box.background = rounded(color)
        box.setPadding(dp(16), dp(14), dp(16), dp(14))
        return box
    }

    // Adds a child with some space above it
    fun LinearLayout.add(view: View, height: Int = ViewGroup.LayoutParams.WRAP_CONTENT, top: Int = 12) {
        val params = LinearLayout.LayoutParams(-1, height)
        params.topMargin = dp(top)
        addView(view, params)
    }

    // Puts views side by side with equal width
    fun side(vararg views: View): LinearLayout {
        val line = row(this)
        for (view in views) {
            val params = LinearLayout.LayoutParams(0, -2, 1f)
            params.setMargins(dp(4), 0, dp(4), 0)
            line.addView(view, params)
        }
        return line
    }

    // One task shown as a card; tapping it opens the details
    fun taskCard(task: Task): View {
        val box = card()
        val today = Rules.today()
        val color = when {
            task.isDone -> TEAL
            Rules.isOverdue(task, today) -> RED
            else -> SOFT
        }
        box.add(text(task.title, 17, WHITE, true), top = 0)
        box.add(text("${task.subject}  •  ${task.priority} priority", 13, SOFT), top = 2)
        box.add(text(Rules.dueText(task, today), 13, color, true), top = 4)
        box.setOnClickListener {
            startActivity(Intent(this, TaskDetailActivity::class.java).putExtra("id", task.id))
        }
        return box
    }
}
