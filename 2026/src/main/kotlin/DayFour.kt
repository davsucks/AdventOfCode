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

        companion object {
            fun legibleColors(): List<Color> = entries.filterNot { it.isIllegible() }
        }
    }

    typealias Barcode = List<Color>

    fun Barcode.isLegible(): Boolean = this.none { it.isIllegible() }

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

    // given a barcode, will return all possible permutations if that barcode
    // has generic colors
    fun Barcode.generateBarcodes(): List<Barcode> {
        // base case
        if (isLegible()) return listOf(this)
        // recursive case, find next illegible character and add all permutations
        val firstIllegibleIdx = this.indexOfFirst { it.isIllegible() }
        return Color.legibleColors().flatMap {
            this.replace(firstIllegibleIdx, it).generateBarcodes()
        }
    }

    // checks that the barcode is completely legible
    // returns the minimum value for that barcode
    fun Barcode.scoreLegibleBarcode(): Int {
        check(isLegible()) { "Barcode was found illegible $this" }
        // slide an ever-widening window over the barcode until the window is
        // able to be repeated without misses
        (1..size).forEach { windowSize ->
            // examine a window of size $windowSize
            val rubrik = this.take(windowSize)
            // if we can scan a window through the entire barcode
            // and every part of the window matches the rubrik,
            // we have a minimum score, and can return that
            val isAMinimumScore =
                this.chunked(windowSize).all { chunk ->
                    chunk
                        .zip(rubrik)
                        .all { (left, right) ->
                            left == right
                        }
                }
            if (isAMinimumScore) {
                return windowSize
            }
        }
        return this.size
    }

    // given a barcode which might have illegible colors, determine the minimum
    // number of instructions to print that barcode
    fun Barcode.minimumNumberOfInstructions(): Int {
        // only need 1 instruction for completely illegible barcode
        if (this.all { it == Color.ILLEGIBLE }) return 1
        // only need 1 instruction if all legible instructions are the same
        if (this.filterNot { it == Color.ILLEGIBLE }.toSet().size == 1) return 1
        // general case
        return this
            .generateBarcodes()
            .map {
                it.scoreLegibleBarcode()
            }.min()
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

    fun partOne() {
        parseInput(DayFour::readFullInput)
            .map {
                it.minimumNumberOfInstructions()
            }.sum()
            .also {
                println(it)
            }
    }

    fun partTwo() {
//        TODO()
    }
}
