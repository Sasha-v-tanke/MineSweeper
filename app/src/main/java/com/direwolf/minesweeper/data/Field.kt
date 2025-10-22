package com.direwolf.minesweeper.data

import com.direwolf.minesweeper.objects.Cell
import com.direwolf.minesweeper.objects.CellType
import java.util.LinkedList

class Field(
    val rows: Int, val cols: Int, cellSize: Int, openCellCallback: (Int, Int) -> Unit,
    setFlagCallback: (Int, Int, Int) -> Unit
) {
    private val cells = Array(rows) { row ->
        Array(cols) { col ->
            Cell(row, col, cellSize, openCellCallback, setFlagCallback)
        }
    }

    fun createStartArea(startX: Int, startY: Int, startAreaSize: Int) {
        val que = LinkedList<Pair<Int, Int>>()
        que.push(Pair(startX, startY))
        var startArea = startAreaSize
        for (dx in -1..1) {
            for (dy in -1..1) {
                if (startX + dx in 0..<rows && startY + dy in 0..<cols) {
                    cells[startX + dx][startY + dy].cellType = CellType.Empty
                    que.push(Pair(startX + dx, startY + dy))
                    startArea--
                }
            }
        }
        while (startArea > 0 && que.isNotEmpty()) {
            val (x, y) = que[0]
            que.removeFirst()
            cells[x][y].cellType = CellType.Empty
            if (x > 0 && isUnknown(x - 1, y)) que.push(Pair(x - 1, y))
            if (y > 0 && isUnknown(x, y - 1)) que.push(Pair(x, y - 1))
            if (x < rows - 1 && isUnknown(x + 1, y)) que.push(Pair(x + 1, y))
            if (y < cols - 1 && isUnknown(x, y + 1)) que.push(Pair(x, y + 1))
            startArea--
        }
    }

    fun createBombs(bombCount: Int) {
        var count = bombCount
        val random = java.util.Random()
        while (count > 0) {
            val x = random.nextInt(rows)
            val y = random.nextInt(cols)
            if (isUnknown(x, y)) {
                count -= 1
                cells[x][y].cellType = CellType.Bomb
            }
        }
    }

    fun fillWithEmpty() {
        for (x in 0..<rows) {
            for (y in 0..<cols) {
                if (isUnknown(x, y)) {
                    cells[x][y].cellType = CellType.Empty
                }
                if (isEmpty(x, y))
                    cells[x][y].bombsAround = countNeighbors(x, y)
            }
        }
    }

    fun openCell(row: Int, col: Int): Int {
        if (isOpened(row, col)) return 0
        cells[row][col].open()
        if (isEmpty(row, col)) {
            var cnt = 1
            if (countNeighbors(row, col) == 0) {
                for (x in -1..1) {
                    for (y in -1..1) {
                        if (row + x in 0..<rows && col + y in 0..<cols) {
                            if (!isOpened(row + x, col + y) && isEmpty(row + x, col + y)) cnt += openCell(row + x, col + y)

                        }
                    }
                }
            }
            return cnt
        }
        return -1
    }

    private fun countNeighbors(x: Int, y: Int): Int {
        var count = 0

        for (dx in -1..1) {
            for (dy in -1..1) {
                if (dx != 0 || dy != 0) {
                    if (x + dx >= rows || x + dx < 0) continue
                    if (y + dy >= cols || y + dy < 0) continue
                    if (isBomb(x + dx, y + dy)) {
                        count += 1
                    }
                }
            }
        }

        return count
    }

    fun getCell(row: Int, col: Int): Cell {
        require(row in 0 until rows && col in 0 until cols) {
            "Invalid cell coordinates: row=$row, col=$col"
        }
        return cells[row][col]
    }

    fun isUnknown(x: Int, y: Int): Boolean {
        return cells[x][y].cellType == CellType.Unknown
    }

    private fun isEmpty(x: Int, y: Int): Boolean {
        return cells[x][y].cellType == CellType.Empty
    }

    fun isOpened(x: Int, y: Int): Boolean {
        return cells[x][y].isOpened
    }

    private fun isBomb(x: Int, y: Int): Boolean {
        return cells[x][y].cellType == CellType.Bomb
    }
}