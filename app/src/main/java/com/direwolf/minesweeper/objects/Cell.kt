package com.direwolf.minesweeper.objects

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
import com.direwolf.minesweeper.R

open class Cell(
    private val row: Int,
    private val col: Int,
    private val cellSize: Int,
    private val openCellCallback: (Int, Int) -> Unit,
    private val setFlagCallback: (Int, Int, Int) -> Unit,
    private var cornerRadius: Float = 8f,
) {
    lateinit var view: CellView
    var isOpened = false
    var cellType: CellType = CellType.Unknown
    var bombsAround = 0
    private var withFlag = false
//    private var touchDown;

    fun createView(context: Context): CellView {
        view = CellView(context)
        view.id = View.generateViewId()
        view.layoutParams = LayoutParams(cellSize, cellSize)
        view.setCornerRadius(cornerRadius)
        view.setOnTouchListener { _, event ->
            touchListener(view, event)
        }
        return view
    }

    private var downX = 0f
    private var downY = 0f
    private var flagHandlerPosted = false
    private val flagHoldTime = 400L // N мс
    private val touchSlop by lazy { ViewConfiguration.get(view.context).scaledTouchSlop }
    private var isPressedByMe = false

    private val flagRunnable = Runnable {
        if (flagHandlerPosted && isPressedByMe) {
            setFlag()
            // флаг поставлен — далее на UP ничего не делаем
            flagHandlerPosted = false
            isPressedByMe = false
            view.isPressed = false
        }
    }

    private fun touchListener(view: View, event: MotionEvent): Boolean {
        if (isOpened) return false

        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = event.x
                downY = event.y

                // помечаем, что этот view начал отслеживать жест
                isPressedByMe = true
                view.isPressed = true

                // планируем установку/снятие флага через N мс
                flagHandlerPosted = true
                view.postDelayed(flagRunnable, flagHoldTime)

                // важно: вернуть true, чтобы гарантированно получать последующие события (UP/CANCEL)
                return true
            }

            MotionEvent.ACTION_MOVE -> {
                if (!isPressedByMe) return false

                val dx = event.x - downX
                val dy = event.y - downY
                val dist = kotlin.math.sqrt(dx * dx + dy * dy)

                if (dist > touchSlop) {
                    // палец ушёл — отменяем отложенный флаг и "сбрасываем" преследование
                    flagHandlerPosted = false
                    view.removeCallbacks(flagRunnable)

                    isPressedByMe = false
                    view.isPressed = false

                    // возвращаем false, чтобы позволить родителю/другим обработчикам работать
                    // но даже если вернуть true — родитель может позже перехватить (onInterceptTouchEvent)
                    return false
                }

                // если движение внутри допуска — продолжаем держать преследование
                return true
            }

            MotionEvent.ACTION_UP -> {
                // если флаг всё ещё запланирован — отменяем
                if (flagHandlerPosted) {
                    flagHandlerPosted = false
                    view.removeCallbacks(flagRunnable)
                }

                val inside = event.x in 0f..view.width.toFloat() &&
                        event.y in 0f..view.height.toFloat()

                // если отпустили внутри, и мы всё ещё "держали" (флаг не сработал) — это короткий тап
                if (inside && isPressedByMe && !withFlag) {
                    openCellCallback(row, col)
                }

                isPressedByMe = false
                view.isPressed = false
                return true
            }

            MotionEvent.ACTION_CANCEL -> {
                // родитель/система перехватили жест — отменяем всё
                if (flagHandlerPosted) {
                    flagHandlerPosted = false
                    view.removeCallbacks(flagRunnable)
                }
                isPressedByMe = false
                view.isPressed = false
                return true
            }
        }

        return false
    }

    fun open() {
        isOpened = true
        when (cellType) {
            CellType.Bomb -> view.boom()
            CellType.Empty -> {
                if (bombsAround == 0) {
                    view.hideImage()
                } else {
                    view.hideImage()
                    view.showNumber(bombsAround)
                }
            }

            else -> TODO()
        }
    }

    private fun setFlag() {
        view.setFlag(withFlag)
        setFlagCallback(row, col, if (withFlag) -1 else 1)
        withFlag = !withFlag
    }
}