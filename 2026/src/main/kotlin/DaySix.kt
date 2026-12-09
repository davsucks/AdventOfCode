package org.example

import java.io.File
import kotlin.math.min

fun main() {
    DaySix.partOne()
//    DaySix.partTwo()
}

object DaySix {
    data class Connection(
        val a: LightId,
        val b: LightId,
    )

    typealias Grid = List<List<Int>>
    typealias LightId = String
    typealias Connections = Map<LightId, Set<LightId>>
    typealias Lookup = Map<LightId, Int>

    fun readInput(file: String): List<String> = File("input/$file").readLines().filterNot { it.isEmpty() }

    fun readTestInput(): List<String> = readInput("day_six_test.txt")

    fun readFullInput(): List<String> = readInput("day_six.txt")

    fun parseConnections(input: String): List<Connection> {
        val split = input.split("-")
        check(split.size == 2) { "input had multiple relationships" }
        val originating = split[0]
        val connections = split[1].split(",")
        return connections.map {
            Connection(originating, it)
        }
    }

    fun floydWarshall(
        connections: Connections,
        lightIdLookup: Map<LightId, Int>,
    ): Grid {
        val gridSize = connections.size
        // initialize grid
        val grid: List<MutableList<Int>> =
            List(gridSize) { i ->
                MutableList(gridSize) { j ->
                    if (i == j) 0 else 99_999_999
                }
            }
        connections.entries.forEach { (lightId, connections) ->
            connections.forEach { connection ->
                grid[lightIdLookup.getValue(lightId)][lightIdLookup.getValue(connection)] = 1
            }
        }

        // main body of the algorithm
        (0..<gridSize).forEach { k ->
            (0..<gridSize).forEach { i ->
                (0..<gridSize).forEach { j ->
                    grid[i][j] = min(grid[i][j], grid[i][k] + grid[k][j])
                }
            }
        }
        return grid
    }

    fun eccentricity(grid: List<List<Int>>): List<Int> = grid.map { row -> row.max() }

    // given a grid index value, will look up it's corresponding LightId
    fun Lookup.reverseLookup(value: Int): LightId = this.entries.find { it.value == value }!!.key

    fun partOne() {
        val connections =
            readFullInput()
                .flatMap(::parseConnections)
                .fold(mapOf<LightId, Set<LightId>>()) { acc, connection ->
                    // connections are bidirectional and uniform weight
                    val aConnections = acc.getOrDefault(connection.a, setOf()) + connection.b
                    val bConnections = acc.getOrDefault(connection.b, setOf()) + connection.a
                    val newConnections =
                        mapOf(
                            connection.a to aConnections,
                            connection.b to bConnections,
                        )

                    acc + newConnections
                }
        val lightIdLookup: Lookup =
            connections.keys.withIndex().associate { (idx, lightId) -> lightId to idx }
        floydWarshall(connections, lightIdLookup)
            .let(::eccentricity)
            .withIndex()
            .minBy { (_, value) -> value }
            .let { (idx, _) ->
                // translate to lightId
                lightIdLookup.reverseLookup(idx)
            }.also(::println)
    }

    fun partTwo() {
        TODO()
    }
}
