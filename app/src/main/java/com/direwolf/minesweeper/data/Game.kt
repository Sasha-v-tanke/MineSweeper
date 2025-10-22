package com.direwolf.minesweeper.data

import android.content.Context
import android.widget.TextView
import android.widget.Toast

class Game(
    private val difficulty: Int, private val mistakes: Int, private val size: Pair<Int, Int>,
    private val mistakesView: TextView, private val bombsView: TextView, private val context: Context
) {
    val field = Field(size.first, size.second, 100, ::openCell, ::setFlag)
    private var doneMistakes = 0
    private var gameOver = false
    private var flags = 0
    private var openBomb = 0
    private var bombCount = 0
    private var openCells = 0

    fun init() {
        val cellCount = size.first * size.second
        bombCount = cellCount * Config.getBombsCount(difficulty) / 100
        updateUI()
    }

    private fun generateField(startX: Int, startY: Int) {
        val cellCount = size.first * size.second
        bombCount = cellCount * Config.getBombsCount(difficulty) / 100
        val startAreaSize = cellCount * Config.getStartArea(difficulty) / 100
        field.createStartArea(startX, startY, startAreaSize)
        field.createBombs(bombCount)
        field.fillWithEmpty()
    }

    private fun openCell(x: Int, y: Int) {
        if (gameOver) return
        if (field.isOpened(x, y)) return
        if (field.isUnknown(x, y)) generateField(x, y)
        val result = field.openCell(x, y)
        if (result == -1) {
            doneMistakes += 1
            if (doneMistakes == mistakes) {
                gameOver = true
                Toast.makeText(context, "Game Over!", Toast.LENGTH_SHORT).show()
            }
            openBomb += 1
            updateUI()
        } else {
            openCells += result
        }
        if (openCells == size.first * size.second - bombCount) {
            gameOver = true

            Toast.makeText(context, "Win!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setFlag(x: Int, y: Int, diff: Int) {
        flags += diff
        updateUI()
    }

    fun updateUI() {
        mistakesView.text = "Mistakes: $doneMistakes/$mistakes"
        bombsView.text = "Bombs: ${bombCount - openBomb - flags}/$bombCount"
    }
}