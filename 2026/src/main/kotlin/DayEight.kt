package org.example

import java.io.File
import java.util.SortedMap

fun main() {
    DayEight.partOne()
    DayEight.partTwo()
}

object DayEight {
    data class Input(val seed: String, val start: Int, val length: Int)

    fun readInput(file: String): List<String> =
        File("input/$file").readLines().map { it.trim() }.filterNot { it.isBlank() }

    fun parseInput(input: List<String>): Input {
        check(input.size == 3) { "Expected 3 lines in the input, but got ${input.size}" }
        val seed = input[0].split(":")[1].trim()
        val start = input[1].split(":")[1].trim().toInt()
        val length = input[2].split(":")[1].trim().toInt()
        return Input(seed, start, length)
    }

    fun computePassword(input: Input): String {
        fun runStep(password: String, n: Int): String {
            // base case
            if (password.length >= input.start + input.length) {
                return password.substring(input.start - 1, input.start - 1 + input.length)
            }
            // recursive case
            val toAppend = password.substring(n - 1, n - 1 + n)
            return runStep("$password${toAppend.reversed()}", n + 1)
        }
        return runStep(input.seed, 1)
    }

    fun readTestInput(): List<String> = readInput("day_eight_test.txt")

    fun readFullInput(): List<String> = readInput("day_eight.txt")

    fun partOne() {
        readFullInput().let {
            val input = parseInput(it)
            val password = computePassword(input)
            println(password)
        }
    }

    data class PartTwoInput(val seed: String, val start: Long, val length: Int)
    typealias Chunks = SortedMap<Long, String>

    // TODO: at some point? I was thinking that because we can't index into strings with longs, and we also don't need anything prior
    // TODO: to the string prior to n, that we could collect chunks in a map and somehow reconstruct the password on the fly
    // TODO: from substrings, but I don't know if that would even work.. The password is going to quickly outpace the rate at which
    // TODO: we ingest it, so a lot of it will be thrown out/useless.
//    fun computePasswordPartTwo(input: PartTwoInput): String {
//        // chunks will store the chunks of the password keyed off the index,
//        // because storing the whole password in a string will be too long
//        fun runStep(chunks: Chunks, n: Long, lastOffset: Long): String {
//            // base case
//            if (n + lastOffset >= input.start + input.length) {
//                // assemble password from chunks
//                val assembledPassword = "${chunks[lastOffset]}${chunks[n]}"
//                val startIndex = (input.start - lastOffset).toInt()
//                val endIndex = startIndex + input.length
//                return assembledPassword.substring(startIndex, endIndex)
//            }
//            // recursive case?
//            // reconstruct the chunk(s) containing the next substring for the password
//            val toAppend = password.substring(n - 1, n - 1 + n)
//            return runStep("$password${toAppend.reversed()}", n + 1)
//        }
//        val chunks: Chunks = sortedMapOf(0L to input.seed)
//        return runStep(input.seed, 1)
//    }
//
//    fun reconstructPasswordChunk(chunks: Chunks, n: Long, previousChunkIdx: Long): String {
//
//    }

    fun partTwo() {
        readFullInput().let {
            val input = parseInput(it)
//            val correctedInput = input.copy(
//                start = input.start + 100_000_000_000_000
//            )
            val password = computePassword(input)
            println(password)
        }
    }
}
