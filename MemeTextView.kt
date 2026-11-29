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

    var strokeColor: Int = Color.BLACK
    var strokeWidthRatio: Float = 0.08f // 8% of font size, just like Imgflip

    override fun onDraw(canvas: Canvas) {
        val originalColor = currentTextColor

        // 1. Draw thick black outline first
        paint.style = Paint.Style.STROKE
        paint.strokeJoin = Paint.Join.ROUND
        paint.strokeMiter = 10f
        paint.strokeWidth = textSize * strokeWidthRatio
        setTextColor(strokeColor)
        super.onDraw(canvas)

        // 2. Draw white fill on top
        paint.style = Paint.Style.FILL
        setTextColor(originalColor)
        super.onDraw(canvas)
    }
}
