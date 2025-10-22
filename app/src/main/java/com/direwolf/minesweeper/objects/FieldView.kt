package com.direwolf.minesweeper.objects

import com.direwolf.minesweeper.data.Field
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import com.direwolf.minesweeper.R

class FieldView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : MoveableLayout(context, attrs, defStyleAttr) {

    private var cellsContainer: ConstraintLayout

    init {
        LayoutInflater.from(context).inflate(R.layout.field_view, this, true)
        cellsContainer = findViewById(R.id.cellsContainer)
    }

    override fun scaleChildren(scaleFactor: Float) {
        cellsContainer.scaleX = scaleFactor
        cellsContainer.scaleY = scaleFactor
    }

    override fun moveChildren(posX: Float, posY: Float) {
        cellsContainer.translationX = posX
        cellsContainer.translationY = posY
    }

    fun initializeField(field: Field) {
        createViews(field)
        setupConstraints(field)
    }

    private fun createViews(field: Field) {
        cellsContainer.removeAllViews()

        for (row in 0 until field.rows) {
            for (col in 0 until field.cols) {
                cellsContainer.addView(field.getCell(row, col).createView(context))
            }
        }
    }

    private fun setupConstraints(field: Field) {
        val constraintSet = ConstraintSet()
        constraintSet.clone(cellsContainer)

        for (row in 0 until field.rows) {
            for (col in 0 until field.cols) {
                val cellView = field.getCell(row, col).view ?: continue

                if (col == 0) {
                    constraintSet.connect(cellView.id, ConstraintSet.START, ConstraintSet.PARENT_ID, ConstraintSet.START)
                } else {
                    val leftCell = field.getCell(row, col - 1).view
                    constraintSet.connect(cellView.id, ConstraintSet.START, leftCell?.id ?: 0, ConstraintSet.END)
                }

                if (row == 0) {
                    constraintSet.connect(cellView.id, ConstraintSet.TOP, ConstraintSet.PARENT_ID, ConstraintSet.TOP)
                } else {
                    val topCell = field.getCell(row - 1, col).view
                    constraintSet.connect(cellView.id, ConstraintSet.TOP, topCell?.id ?: 0, ConstraintSet.BOTTOM)
                }
            }
        }

        constraintSet.applyTo(cellsContainer)
    }
}