package org.example

import java.io.File

fun main() {
    println("partOne = ${DayOne.partOne()}")
    println("partTwo = ${DayOne.partTwo()}")
}

object DayOne {
    fun readInput(file: String): List<String> = File("input/$file").readLines()

    fun readTestInput(): List<String> = readInput("day_one_test.txt")

    fun readFullInput(): List<String> = readInput("day_one.txt")

    fun parseInput(inputFn: () -> List<String>): List<Int> = inputFn().filter { it.isNotEmpty() }.map { it.toInt() }

    fun toOccurrences(containerIds: List<Int>): Map<Int, Int> =
        containerIds.fold(mapOf<Int, Int>()) { acc, it ->
            val current = acc.getOrDefault(it, 0)
            acc + (it to current + 1)
        }

    fun sortByOccurrences(occurrences: Map<Int, Int>): List<Pair<Int, Int>> =
        occurrences.toList().sortedByDescending { (_, value) -> value }

    fun sortByOccurrencesDescending(occurrences: Map<Int, Int>): List<Pair<Int, Int>> = sortByOccurrences(occurrences).reversed()

    fun partOne(): Int =
        parseInput(DayOne::readFullInput)
            .let {
                toOccurrences(it)
            }.let {
                sortByOccurrencesDescending(it)
            }.take(3)
            .map { (key, _) ->
                key
            }.fold(1) { acc, it ->
                acc * it
            }

    fun partTwo(): Int =
        parseInput(DayOne::readFullInput)
            .let {
                toOccurrences(it)
            }.let {
                sortByOccurrences(it)
            }.let {
                it.take(3)
            }.map { (key, _) ->
                key
            }.fold(1) { acc, it ->
                acc * it
            }
}
