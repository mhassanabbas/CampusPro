package com.hassan.campuspro

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.LinearLayout

// Task list with search and filter
class TasksActivity : BaseActivity() {

    private var filter = "All"
    private var query = ""
    private lateinit var list: LinearLayout
    private lateinit var chips: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        filter = savedInstanceState?.getString("filter") ?: "All"
        val screen = page("My Tasks", 1)

        screen.add(button("+  New task") {
            startActivity(Intent(this, TaskFormActivity::class.java))
        })

        val search = input("Search title or subject")
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                query = s.toString()
                refresh()
            }
        })
        screen.add(search)

        chips = row(this)
        screen.add(chips)
        list = column(this)
        screen.add(list)
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("filter", filter)
    }

    private fun refresh() {
        chips.removeAllViews()
        for (name in Rules.FILTERS) {
            val chip = button(name, if (name == filter) TEAL else CARD) {
                filter = name
                refresh()
            }
            chip.setAllCaps(false)
            chips.addView(chip, LinearLayout.LayoutParams(0, -2, 1f))
        }

        list.removeAllViews()
        val shown = Rules.filter(db.tasks(), filter, query, Rules.today())
        if (shown.isEmpty()) list.add(text("No tasks here.", 14, SOFT))
        for (task in shown) list.add(taskCard(task))
    }
}
