package org.example

import java.io.File

fun main() {
    DayFive.partOne()
    DayFive.partTwo()
}

object DayFive {
    typealias Screen = String
    typealias Sequence = List<Button>

    abstract class Button {
        abstract fun press(screen: Screen): Screen
    }

    class Numeric(
        val num: Int,
    ) : Button() {
        init {
            require(num <= 9)
        }

        override fun press(screen: Screen): Screen {
            val toAppend = num.toString()
            return if (screen == "0") {
                toAppend
            } else {
                "${screen}$toAppend"
            }
        }
    }

    class Multiply(
        val operand: Int,
    ) : Button() {
        init {
            require(operand <= 9)
        }

        override fun press(screen: Screen): Screen = (screen.toInt() * operand).toString()
    }

    class Divide(
        val operand: Int,
    ) : Button() {
        init {
            require(operand <= 9)
        }

        override fun press(screen: Screen): Screen = (screen.toInt() / operand).toString()
    }

    class Replace(
        val old: Int,
        val new: Int,
    ) : Button() {
        init {
            require(old <= 9) { "old must be less than 10, received $old" }
            require(new <= 9) { "new must be less than 10, received $old" }
        }

        override fun press(screen: Screen): Screen = screen.replace(old.toString(), new.toString())
    }

    class Oct : Button() {
        override fun press(screen: Screen): Screen = Integer.toOctalString(screen.toInt())
    }

    class Backspace : Button() {
        override fun press(screen: Screen): Screen =
            if (screen.length == 1) {
                "0"
            } else {
                screen.dropLast(1)
            }
    }

    fun readInput(file: String): List<String> =
        File("input/$file").readLines().flatMap {
            it.split(' ').map(
                String::trim,
            )
        }

    fun readTestInput(): List<String> = readInput("day_five_test.txt")

    fun readFullInput(): List<String> = readInput("day_five.txt")

    // will generate all possible 3-sequence button presses
    fun generateButtonPresses(buttons: List<Button>): List<Sequence> {
        val allSequences = mutableListOf<Sequence>()

        fun generateSequence(presses: Sequence) {
            if (presses.size == 3) {
                allSequences.add(presses)
            } else {
                // we want to add sequences less than 3
                allSequences.add(presses)
                // add all subsequent sequences
                buttons.forEach {
                    generateSequence(presses + it)
                }
            }
        }
        generateSequence(listOf())
        return allSequences
    }

    // will generate all possible screens that are under length 4
    fun generateAllScreens(buttons: List<Button>): Set<Screen> {
        val visitedScreens = mutableSetOf<Screen>()

        fun visitScreen(currentScreen: Screen) {
            visitedScreens.add(currentScreen)
            // press each button, and visit if it unveils a new screen
            buttons.forEach {
                var newScreen = it.press(currentScreen)
                if (newScreen.length > 4) {
                    newScreen = currentScreen
                }
                if (!visitedScreens.contains(newScreen)) {
                    visitScreen(newScreen)
                }
            }
        }
        // visit 0 and recurse from there
        visitScreen("0")
        return visitedScreens
    }

    fun parseReplace(input: String) =
        input.split("->").let {
            require(it.size == 2) { "Replace found more than two operands: $it" }
            Replace(it[0].toInt(), it[1].toInt())
        }

    fun parseDivide(input: String) = Divide(input.drop(1).toInt())

    fun parseMultiply(input: String) = Multiply(input.drop(1).toInt())

    fun parseNumeric(input: String) = Numeric(input.toInt())

    fun parseButton(rawInput: String): Button =
        rawInput
            .let {
                // remove braces
                it.drop(1).dropLast(1)
            }.let {
                when {
                    it == "bksp" -> {
                        Backspace()
                    }

                    it == "oct" -> {
                        Oct()
                    }

                    it.contains("->") -> {
                        parseReplace(it)
                    }

                    it.contains("/") -> {
                        parseDivide(it)
                    }

                    it.contains("*") -> {
                        parseMultiply(it)
                    }

                    else -> {
                        parseNumeric(it)
                    }
                }
            }

    fun runSequence(sequence: Sequence): Screen =
        sequence.fold("0") { currentScreen, button ->
            button.press(currentScreen)
        }

    fun parseInput(inputFn: () -> List<String>): List<Button> =
        inputFn()
            .map(::parseButton)

    fun partOne() {
        parseInput(DayFive::readFullInput)
            .let {
                generateButtonPresses(it)
            }.map {
                runSequence(it)
            }.toSet()
            .sumOf {
                it.toInt()
            }.let {
                println(it)
            }
    }

    fun partTwo() {
        parseInput(DayFive::readFullInput)
            .let {
                generateAllScreens(it)
            }.sumOf {
                it.toInt()
            }.let {
                println(it)
            }
    }
}
