package com.direwolf.minesweeper.data

data object Config {
    private val difficultyNames = listOf("Easy", "Normal", "Hard")
    private val sizesList = listOf(Pair(5, 5), Pair(10, 10))
    private val mistakesList = listOf(0, 3, 10)
    private val startAres = listOf(20, 15, 10)
    private val bombsCount = listOf(50, 60, 70)

    fun getDifficultyName(index: Int): String {
        return difficultyNames[index]
    }

    fun getDifficultySize(): Int {
        return difficultyNames.size
    }

    fun getSizesName(index: Int): Pair<Int, Int> {
        return sizesList[index]
    }

    fun getSizesSize(): Int {
        return sizesList.size
    }

    fun getMistakesName(index: Int): Int {
        return mistakesList[index]
    }

    fun getMistakesSize(): Int {
        return mistakesList.size
    }

    fun getStartArea(difficultyIndex: Int): Int {
        return startAres[difficultyIndex]
    }

    fun getBombsCount(difficultyIndex: Int): Int {
        return bombsCount[difficultyIndex]
    }
}