package com.example.myapplication.views

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import android.view.animation.DecelerateInterpolator

class Step5FinalView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var progress = 0f   // 0–100
    private var animator: ValueAnimator? = null

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#E8EAF6")
        style = Paint.Style.STROKE
        strokeWidth = 50f
    }

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FF5722")
        style = Paint.Style.STROKE
        strokeWidth = 50f
        strokeCap = Paint.Cap.ROUND  // zaokrąglone końce łuku
    }

    private val percentPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#1A237E")
        textSize = 90f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#7986CB")
        textSize = 32f
        textAlign = Paint.Align.CENTER
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val cx = width / 2f
        val cy = height / 2f
        val padding = bgPaint.strokeWidth
        val rect = RectF(padding, padding, width - padding, height - padding)

        // Szare tło
        canvas.drawArc(rect, 0f, 360f, false, bgPaint)

        // Łuk postępu
        val sweepAngle = 360f * (progress / 100f)
        canvas.drawArc(rect, -90f, sweepAngle, false, arcPaint)

        // Procenty w środku
        canvas.drawText("${progress.toInt()}%", cx, cy + percentPaint.textSize / 3f, percentPaint)
        canvas.drawText("ukończono", cx, cy + percentPaint.textSize + 15f, labelPaint)
    }

    fun startAnimation(targetPercent: Int = 75) {
        animator?.cancel()
        progress = 0f

        animator = ValueAnimator.ofFloat(0f, targetPercent.toFloat()).apply {
            duration = 2000
            interpolator = DecelerateInterpolator()   // naturalnie zwalnia na końcu
            addUpdateListener { animation ->
                progress = animation.animatedValue as Float
                invalidate()
            }
            start()
        }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        animator?.cancel()
    }
}
