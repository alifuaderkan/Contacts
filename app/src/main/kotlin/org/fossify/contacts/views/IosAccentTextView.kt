package org.fossify.contacts.views

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.widget.TextViewCompat
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.contacts.helpers.toColorStateList

/** A text in the accent color, like the tappable field labels of iOS edit screens. */
class IosAccentTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : AppCompatTextView(context, attrs) {

    init {
        applyAccentColor()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        applyAccentColor()
    }

    private fun applyAccentColor() {
        if (isInEditMode) {
            return
        }

        val accentColor = context.getProperPrimaryColor()
        setTextColor(accentColor)
        TextViewCompat.setCompoundDrawableTintList(this, accentColor.toColorStateList())
    }
}
