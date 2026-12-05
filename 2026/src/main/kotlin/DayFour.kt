package org.example

import java.io.File

fun main() {
    DayFour.partOne()
    DayFour.partTwo()
}

object DayFour {
    enum class Color(
        val code: Char,
    ) {
        RED('r'),
        ORANGE('o'),
        YELLOW('y'),
        GREEN('g'),
        BLUE('b'),
        VIOLET('v'),
        ILLEGIBLE('?'),
        ;

        override fun toString() = code.toString()

        fun isIllegible() = this == ILLEGIBLE

        fun isLegible() = !isIllegible()
    }

    typealias Barcode = List<Color>

    fun Barcode.replace(
        targetIdx: Int,
        newColor: Color,
    ): Barcode =
        this.mapIndexed { idx, color ->
            if (targetIdx == idx) {
                newColor
            } else {
                color
            }
        }

    fun readInput(file: String): List<String> = File("input/$file").readLines()

    fun readTestInput(): List<String> = readInput("day_four_test.txt")

    fun readFullInput(): List<String> = readInput("day_four.txt")

    fun parseInput(inputFn: () -> List<String>): List<Barcode> =
        inputFn().map { rawBarcode ->
            rawBarcode.map { rawChar ->
                Color.entries.find { it.code == rawChar }
                    ?: throw IllegalArgumentException("Could not find color for $rawChar")
            }
        }

    fun Barcode.minimumNumberOfInstructions(): Int {
        (1..size).forEach { windowSize ->
            // create a window using the tape, starting from 1
            var rubric = this.take(windowSize)
            // if we can scan a window through the entire barcode
            // and every part of the window matches the rubric,
            // we have a minimum score, and can return that
            this.chunked(windowSize).all { chunk ->
                // for each chunk, we write any known colors into the rubric
                // if the rubric is illegible, if there are any collisions
                // we kick out
                chunk.forEachIndexed { idx, color ->
                    val rubricIsIllegible = rubric[idx].isIllegible()
                    val colorIsLegible = color.isLegible()
                    if (rubricIsIllegible && colorIsLegible) {
                        rubric = rubric.replace(idx, color)
                    }
                    if (rubric[idx] != color && colorIsLegible) {
                        return@forEach
                    }
                }
                true
            }
            return windowSize
        }
        return this.size
    }

    fun partOne() {
        parseInput(DayFour::readFullInput)
            .sumOf {
                it.minimumNumberOfInstructions()
            }.also {
                println(it)
            }
    }

    fun partTwo() {
        parseInput(DayFour::readFullInput)
            .flatten()
            .minimumNumberOfInstructions()
            .also {
                println(it)
            }
    }
}
