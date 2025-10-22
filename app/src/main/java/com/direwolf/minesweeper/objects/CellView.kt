package com.direwolf.minesweeper.objects

import android.content.Context
import android.graphics.Color
import android.util.AttributeSet
import android.util.TypedValue
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import com.direwolf.minesweeper.R

class CellView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private var cellImageView: ImageView
    private var cellCardView: CardView
    private var numberView: TextView

    var imageResource: Int = 0
        set(value) {
            field = value
            cellImageView.setImageResource(value)
        }

    init {
        LayoutInflater.from(context).inflate(R.layout.unknown_cell, this, true)

        cellCardView = findViewById(R.id.cellCardView)
        cellImageView = findViewById(R.id.cellImageView)
        numberView = findViewById(R.id.numberView)

        cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.CellBack))
//        cellCardView.setCardBackgroundColor(resources.getColor(R.color.dark_gray))
    }

    fun setCornerRadius(radius: Float) {
        cellCardView.radius = radius
    }

    fun hideImage() {
        cellImageView.visibility = ImageView.GONE
        cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.OpenCell))
    }

    fun showNumber(number: Int) {
        cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.OpenCell))
        numberView.setBackgroundColor(context.getThemeColor(R.attr.OpenCell))
        numberView.visibility = TextView.VISIBLE
//        numberView.setTypeface(numberView.typeface, Typeface.BOLD)
        numberView.setTextColor(colorForBombsAround(number))
        numberView.text = "$number"
    }

    fun colorForBombsAround(count: Int): Int {
        return when (count) {
            1 -> context.getThemeColor(R.attr.color1)
            2 -> context.getThemeColor(R.attr.color2)
            3 -> context.getThemeColor(R.attr.color3)
            4 -> context.getThemeColor(R.attr.color4)
            5 -> context.getThemeColor(R.attr.color5)
            6 -> context.getThemeColor(R.attr.color6)
            7 -> context.getThemeColor(R.attr.color7)
            8 -> context.getThemeColor(R.attr.color8)
            else -> Color.BLACK
        }
    }

    private fun Context.getThemeColor(attrResId: Int): Int {
        val typedValue = TypedValue()
        theme.resolveAttribute(attrResId, typedValue, true)
        return if (typedValue.resourceId != 0)
            ContextCompat.getColor(this, typedValue.resourceId)
        else
            typedValue.data
    }

    fun setFlag(withFlag: Boolean) {
        if (withFlag) {
            imageResource = 0
            cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.CellBack))
            numberView.setBackgroundColor(context.getThemeColor(R.attr.CellBack))
        } else {
            imageResource = R.drawable.flag
            cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.OpenCell))
            numberView.setBackgroundColor(context.getThemeColor(R.attr.OpenCell))
        }
    }

    fun boom() {
        imageResource = R.drawable.boom
        cellCardView.setCardBackgroundColor(context.getThemeColor(R.attr.OpenCell))
        numberView.setBackgroundColor(context.getThemeColor(R.attr.OpenCell))
    }
}

