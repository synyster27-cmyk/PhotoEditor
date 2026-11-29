package ja.burhanrashid52.photoeditor

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView

class MemeTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : AppCompatTextView(context, attrs, defStyleAttr) {

    var fillColor: Int = Color.WHITE
    var outlineColor: Int = Color.BLACK
    var outlineWidthRatio: Float = 0.08f

    fun setStrokeColor(color: Int) {
        outlineColor = color
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        val originalStyle = paint.style
        val originalStrokeWidth = paint.strokeWidth
        val originalStrokeMiter = paint.strokeMiter
        val originalJoin = paint.strokeJoin

        if (outlineColor != Color.TRANSPARENT) {
            paint.style = Paint.Style.STROKE
            paint.strokeJoin = Paint.Join.ROUND
            paint.strokeMiter = 10f
            paint.strokeWidth = textSize * outlineWidthRatio
            super.setTextColor(outlineColor)
            super.onDraw(canvas)
        }

        paint.style = Paint.Style.FILL
        paint.strokeWidth = 0f
        super.setTextColor(fillColor)
        super.onDraw(canvas)

        paint.style = originalStyle
        paint.strokeWidth = originalStrokeWidth
        paint.strokeMiter = originalStrokeMiter
        paint.strokeJoin = originalJoin
    }
}
