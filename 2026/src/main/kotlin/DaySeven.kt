package org.example

import java.io.File

fun main() {
    DaySeven.partOne()
    DaySeven.partTwo()
}

object DaySeven {
    typealias Label = String
    typealias InstructionLookup = Map<Label, Instruction>

    data class Point(
        val x: Int,
        val y: Int,
    ) {
        operator fun plus(other: Point) = Point(x + other.x, y + other.y)

        operator fun div(dividend: Int) = Point(x / dividend, y / dividend)
    }

    data class Translation(
        val xDiff: Int,
        val yDiff: Int,
    )

    sealed interface Instruction {
        fun resolve(instructionLookup: InstructionLookup): Location

        fun label(): Label

        fun resolvePoint(
            instructionLookup: InstructionLookup,
            label: Label,
        ): Point = instructionLookup.getValue(label).resolve(instructionLookup).point

        data class Location(
            val label: Label,
            val point: Point,
        ) : Instruction {
            override fun resolve(instructionLookup: InstructionLookup): Location = this

            override fun label() = label
        }

        data class Relative(
            val label: Label,
            val translation: Translation,
            val from: Label,
        ) : Instruction {
            override fun resolve(instructionLookup: InstructionLookup): Location {
                val (fromX, fromY) = resolvePoint(instructionLookup, from)
                return Location(
                    label,
                    Point(fromX + translation.xDiff, fromY + translation.yDiff),
                )
            }

            override fun label() = label
        }

        data class Between(
            val label: Label,
            val locationOne: Label,
            val locationTwo: Label,
        ) : Instruction {
            override fun resolve(instructionLookup: InstructionLookup): Location {
                val resolvedLocationOne = resolvePoint(instructionLookup, locationOne)
                val resolvedLocationTwo = resolvePoint(instructionLookup, locationTwo)
                val finalPoint = (resolvedLocationOne + resolvedLocationTwo) / 2
                return Location(
                    label,
                    finalPoint,
                )
            }

            override fun label() = label
        }
    }

    fun readInput(file: String): List<String> = File("input/$file").readLines().map { it.trim() }.filterNot { it.isEmpty() }

    fun readTestInput(): List<String> = readInput("day_seven_test.txt")

    fun readFullInput(): List<String> = readInput("day_seven.txt")

    // `label` is at `Point`
    fun parseLocation(input: String): Instruction.Location {
        val split = input.split(" is at ").map { it.trim() }
        check(split.size == 2) { "location parsed invalid input: $input" }
        val label = split[0]
        val coords = split[1].split(',')
        check(coords.size == 2) { "coordinate parsing for location failed: ${split[1]}" }
        return Instruction.Location(
            label,
            Point(coords[0].toInt(), coords[1].toInt()),
        )
    }

    // `label` is `Translation` from `from`
    fun parseRelative(input: String): Instruction.Relative {
        val firstSplit = input.split(" is ").map { it.trim() }
        check(firstSplit.size == 2) { "parsing relative, input was ill-formed: $input" }
        val label = firstSplit[0]
        val secondSplit = firstSplit[1].split(" from ").map { it.trim() }
        check(secondSplit.size == 2) { "parsing relative, first split was ill-formed: ${firstSplit[1]}" }
        val translation = parseTranslation(secondSplit[0])
        val from = secondSplit[1]
        return Instruction.Relative(
            label,
            translation,
            from,
        )
    }

    // `label` is between `locationOne` and `locationTwo`
    fun parseBetween(input: String): Instruction.Between {
        val firstSplit = input.split(" is between ").map { it.trim() }
        check(firstSplit.size == 2) { "parseBetween, input was ill-formed: $input" }
        val label = firstSplit[0]
        val secondSplit = firstSplit[1].split(" and ").map { it.trim() }
        check(secondSplit.size == 2) { "parseBetween, first split was ill-formed: ${firstSplit[1]}" }
        return Instruction.Between(
            label,
            secondSplit[0],
            secondSplit[1],
        )
    }

    fun parseTranslation(input: String): Translation {
        val coords = input.split(',').map { it.trim() }
        check(coords.size == 2) { "parsingTranslation: input was ill-formed: $input" }
        return Translation(coords[0].toInt(), coords[1].toInt())
    }

    fun parseInstruction(input: String): Instruction =
        when {
            input.contains("is at") -> parseLocation(input)
            input.contains("is between") -> parseBetween(input)
            else -> parseRelative(input)
        }

    fun parseInput(input: List<String>): InstructionLookup =
        input.fold(mapOf()) { acc, rawInput ->
            val instruction = parseInstruction(rawInput)
            acc + mapOf(instruction.label() to instruction)
        }

    fun partOne() {
        val instructionLookup = parseInput(readFullInput())
        val shovelInstruction =
            instructionLookup["SHOVEL"] ?: throw IllegalStateException("shovel instruction not found")
        println(shovelInstruction.resolve(instructionLookup))
    }

    fun partTwo() {
        val instructionLookup = parseInput(readFullInput())
        val shovelInstruction =
            instructionLookup["X"] ?: throw IllegalStateException("X instruction not found")
        println(shovelInstruction.resolve(instructionLookup))
    }
}
