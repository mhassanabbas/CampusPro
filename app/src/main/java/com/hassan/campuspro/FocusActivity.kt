package com.hassan.campuspro

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.os.CountDownTimer
import android.view.WindowManager
import android.widget.Toast
import java.util.Locale

// Pomodoro style study timer. We save the END TIME, so the timer
// stays correct even if you leave the screen or rotate the phone.
class FocusActivity : BaseActivity() {

    private var timer: CountDownTimer? = null
    private lateinit var ring: RingView
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("focus", Context.MODE_PRIVATE)
    }

    override fun onResume() {
        super.onResume()
        show()
    }

    override fun onPause() {
        super.onPause()
        timer?.cancel()
    }

    private fun show() {
        timer?.cancel()
        val screen = page("Focus Timer", 4)
        ring = RingView(this)
        screen.add(ring, dp(280), 24)

        val end = prefs.getLong("end", 0)
        val minutes = prefs.getInt("minutes", 25)
        if (end == 0L) {
            window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            ring.show(0f, "$minutes:00", "ready", false)
            screen.add(text("Choose a length to start", 14, SOFT))
            screen.add(side(
                button("25 min") { start(25) },
                button("45 min") { start(45) },
                button("60 min") { start(60) }
            ))
        } else {
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            screen.add(button("Give up", RED) {
                prefs.edit().remove("end").apply()
                show()
            })
            val left = end - System.currentTimeMillis()
            if (left <= 0) {
                complete(minutes)
                return
            } else {
                timer = object : CountDownTimer(left, 500) {
                    override fun onTick(remaining: Long) = draw(remaining, minutes)
                    override fun onFinish() = complete(minutes)
                }.start()
                draw(left, minutes)
            }
        }
        screen.add(text("Today: ${db.minutesOn(Rules.today())} focus minutes", 16, TEAL, true), top = 20)
    }

    private fun start(minutes: Int) {
        prefs.edit().putInt("minutes", minutes)
            .putLong("end", System.currentTimeMillis() + minutes * 60000L).apply()
        show()
    }

    private fun draw(remaining: Long, minutes: Int) {
        val seconds = (remaining + 999) / 1000
        val label = String.format(Locale.US, "%d:%02d", seconds / 60, seconds % 60)
        ring.show(1f - remaining / (minutes * 60000f), label, "stay focused", false)
    }

    private fun complete(minutes: Int) {
        prefs.edit().remove("end").apply()
        db.addSession(Rules.today(), minutes)
        Toast.makeText(this, "Great work! $minutes minutes saved", Toast.LENGTH_LONG).show()
        show()
    }
}
