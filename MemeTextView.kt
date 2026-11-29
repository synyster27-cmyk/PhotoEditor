
package ja.burhanrashid52.photoeditor

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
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

    override fun onDraw(canvas: Canvas) {
        if (outlineColor != Color.TRANSPARENT) {
            paint.style = Paint.Style.STROKE
            paint.strokeJoin = Paint.Join.ROUND
            paint.strokeMiter = 10f
            paint.strokeWidth = textSize * outlineWidthRatio
            super.setTextColor(outlineColor)
            super.onDraw(canvas)
        }

        paint.style = Paint.Style.FILL
        super.setTextColor(fillColor)
        super.onDraw(canvas)
    }

    fun applyMemeStyle(fill: Int, outline: Int, typeface: Typeface?) {
        fillColor = fill
        outlineColor = outline
        typeface?.let { setTypeface(it, Typeface.BOLD) }
        invalidate()
    }
}
