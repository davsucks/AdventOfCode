package org.example

import java.io.File

fun main() {
    DayFour.partOne()
    DayFour.partTwo()
}

object DayFour {
    fun readInput(file: String): List<String> = File("input/$file").readLines()

    fun readTestInput(): List<String> = readInput("day_four_test.txt")

    fun readFullInput(): List<String> = readInput("day_four.txt")

    fun parseInput(inputFn: () -> List<String>) {
        TODO()
    }

    fun partOne() {
        TODO()
    }

    fun partTwo() {
        TODO()
    }
}
