package org.fossify.contacts.views

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.text.TextPaint
import android.text.TextUtils
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.appcompat.widget.AppCompatImageView
import org.fossify.commons.extensions.getProperTextColor

/**
 * The "add phone", "add email"... row of iOS edit screens: a round plus followed by a label.
 * It stays an ImageView, so code that tints and toggles the old plus buttons keeps working,
 * and draws its content description as the label next to the glyph.
 */
class IosAddRowView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : AppCompatImageView(context, attrs) {

    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, LABEL_TEXT_SIZE_SP, resources.displayMetrics)
    }
    private val labelGap = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        LABEL_GAP_DP,
        resources.displayMetrics
    )

    init {
        updateScaleType()
    }

    override fun onRtlPropertiesChanged(layoutDirection: Int) {
        super.onRtlPropertiesChanged(layoutDirection)
        updateScaleType()
    }

    private fun isRtl() = layoutDirection == View.LAYOUT_DIRECTION_RTL

    private fun updateScaleType() {
        scaleType = if (isRtl()) ScaleType.FIT_END else ScaleType.FIT_START
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val label = contentDescription?.toString() ?: return
        val glyphSize = (height - paddingTop - paddingBottom).toFloat()
        val available = width - paddingStart - paddingEnd - glyphSize - labelGap
        if (available <= 0) {
            return
        }

        textPaint.color = context.getProperTextColor()
        val text = TextUtils.ellipsize(label, textPaint, available, TextUtils.TruncateAt.END).toString()
        val baseline = height / 2f - (textPaint.descent() + textPaint.ascent()) / 2f
        val x = if (isRtl()) {
            width - paddingEnd - glyphSize - labelGap - textPaint.measureText(text)
        } else {
            paddingStart + glyphSize + labelGap
        }

        canvas.drawText(text, x, baseline, textPaint)
    }

    companion object {
        private const val LABEL_TEXT_SIZE_SP = 17f
        private const val LABEL_GAP_DP = 14f
    }
}
