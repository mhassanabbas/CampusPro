package com.hassan.campuspro

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.View

// A circular progress ring that we draw ourselves on a Canvas
class RingView(context: Context) : View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var progress = 0f          // 0 to 1
    private var label = ""
    private var caption = ""

    fun show(value: Float, label: String, caption: String, animate: Boolean = true) {
        this.label = label
        this.caption = caption
        if (!animate) {
            progress = value
            invalidate()               // ask Android to draw again
            return
        }
        val animator = ValueAnimator.ofFloat(0f, value)
        animator.duration = 900
        animator.addUpdateListener {
            progress = it.animatedValue as Float
            invalidate()
        }
        animator.start()
    }

    override fun onDraw(canvas: Canvas) {
        val size = minOf(width, height).toFloat()
        val stroke = size * 0.09f
        val cx = width / 2f
        val cy = height / 2f
        val r = size / 2 - stroke
        val box = RectF(cx - r, cy - r, cx + r, cy + r)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = stroke
        paint.strokeCap = Paint.Cap.ROUND
        paint.color = Color.parseColor("#2C2E4A")
        canvas.drawArc(box, 0f, 360f, false, paint)
        paint.color = Color.parseColor("#00CEC9")
        canvas.drawArc(box, -90f, 360f * progress, false, paint)   // -90 = start at top

        paint.style = Paint.Style.FILL
        paint.textAlign = Paint.Align.CENTER
        paint.color = Color.WHITE
        paint.textSize = size * 0.19f
        canvas.drawText(label, cx, cy + size * 0.03f, paint)
        paint.color = Color.parseColor("#A4A7C6")
        paint.textSize = size * 0.07f
        canvas.drawText(caption, cx, cy + size * 0.17f, paint)
    }
}

// Seven bars: focus minutes of the last week
class BarView(context: Context, private val values: List<Int>, private val labels: List<String>) :
    View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    override fun onDraw(canvas: Canvas) {
        val slot = width.toFloat() / values.size
        val text = height * 0.11f
        val chart = height - 2.6f * text
        val highest = maxOf(values.maxOrNull() ?: 0, 1)
        paint.textAlign = Paint.Align.CENTER
        paint.textSize = text
        for (i in values.indices) {
            val x = slot * i + slot / 2
            val top = 1.3f * text + chart - chart * values[i] / highest
            paint.color = Color.parseColor("#6C5CE7")
            canvas.drawRect(x - slot * 0.25f, top, x + slot * 0.25f, 1.3f * text + chart + 3, paint)
            paint.color = Color.WHITE
            canvas.drawText(values[i].toString(), x, top - 6, paint)
            paint.color = Color.parseColor("#A4A7C6")
            canvas.drawText(labels[i], x, height - text * 0.3f, paint)
        }
    }
}
