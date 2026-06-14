package com.example.myapplication.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class Step3StaticArcView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.LTGRAY
        style = Paint.Style.STROKE
        strokeWidth = 40f
    }

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FF9800")
        style = Paint.Style.STROKE
        strokeWidth = 40f
        strokeCap = Paint.Cap.ROUND
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val padding = bgPaint.strokeWidth
        val rect = RectF(padding, padding, width - padding, height - padding)

        // Szary okrąg jako tło
        canvas.drawArc(rect, 0f, 360f, false, bgPaint)

        // Kolorowy łuk – statyczny, 75% (270°), startuje od góry (-90°)
        canvas.drawArc(rect, -90f, 270f, false, arcPaint)
    }
}
