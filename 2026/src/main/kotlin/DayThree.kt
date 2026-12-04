package org.example

import java.io.File

fun main() {
    DayThree.partOne()
    DayThree.partTwo()
}

object DayThree {
    typealias Map = List<List<Char>>

    operator fun Map.get(point: Point): Char = this[point.y][point.x]

    fun Char.isTree() = this == '#'

    data class Point(
        val x: Int,
        val y: Int,
    ) {
        operator fun minus(other: Point): Vector = Vector(x - other.x, y - other.y)

        operator fun plus(other: Vector): Point = Point(x + other.x, y + other.y)
    }

    data class Vector(
        val x: Int,
        val y: Int,
    ) {
        fun rotate90Degrees() = Vector(-y, x)

        operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
    }

    fun readInput(file: String): List<String> = File("input/$file").readLines()

    fun readTestInput(): List<String> = readInput("day_three_test.txt")

    fun readFullInput(): List<String> = readInput("day_three.txt")

    fun parseInput(inputFn: () -> List<String>): Map =
        inputFn()
            .filter { it.isNotEmpty() }
            .map { it.toList() }

    // applies the vector to the point and returns true if the resulting cell is a tree, and false if not
    fun isTree(
        map: Map,
        point: Point,
        vector: Vector,
    ): Boolean =
        try {
            map[point + vector].isTree()
        } catch (_: IndexOutOfBoundsException) {
            false
        }

    // given an origin and an offset
    // will check if all other cells are trees
    fun isTreeSquare(
        map: Map,
        origin: Point,
        offset: Vector,
    ): Boolean {
        // check if other three corners are trees by doing *math*
        val isTopRightTree = isTree(map, origin, offset)
        val isBottomRightTree = isTree(map, origin, offset + offset.rotate90Degrees())
        val isBottomLeftTree = isTree(map, origin, offset.rotate90Degrees())
        return isTopRightTree && isBottomRightTree && isBottomLeftTree
    }

    // will generate points to inspect including diagonals
    fun generatePointsForDiagonals(
        map: Map,
        from: Point,
    ): Iterator<Point> =
        iterator {
            val rowLength = map[0].size
            val rangeToCheck = rowLength - 1
            ((from.x + 1)..rangeToCheck).forEach { curColIdx ->
                (from.y..rangeToCheck).forEach { curRowIdx ->
                    yield(Point(curColIdx, curRowIdx))
                }
            }
        }

    // will generate points to inspect along the row
    fun generatePoints(
        map: Map,
        from: Point,
    ): Iterator<Point> =
        iterator {
            val rowLength = map[0].size
            val rangeToCheck = rowLength - 1
            ((from.x + 1)..rangeToCheck).forEach { curColIdx ->
                yield(Point(curColIdx, from.y))
            }
        }

    // iterates through the points and counts the number of tree squares from the origin
    fun countSquareTrees(
        map: Map,
        origin: Point,
        pointIterator: Iterator<Point>,
    ): Int =
        pointIterator
            .asSequence()
            .map { nextPoint ->
                if (map[nextPoint].isTree()) {
                    // found one corner, calculate vector from original cell to here
                    val difference = nextPoint - origin
                    isTreeSquare(map, origin, difference)
                } else {
                    false
                }
            }.count { it }

    fun sumTreeSquares(
        inputFn: () -> List<String>,
        pointIterator: (Map, Point) -> Iterator<Point>,
    ): Int {
        val map = parseInput(inputFn)
        var boxCount = 0
        map.forEachIndexed { rowIdx, row ->
            row.forEachIndexed { colIdx, _ ->
                val currentPoint = Point(colIdx, rowIdx)
                if (map[currentPoint].isTree()) {
                    boxCount += countSquareTrees(map, currentPoint, pointIterator(map, currentPoint))
                }
            }
        }
        return boxCount
    }

    fun partOne() {
        println(sumTreeSquares(DayThree::readFullInput, DayThree::generatePoints))
    }

    fun partTwo() {
        println(sumTreeSquares(DayThree::readFullInput, DayThree::generatePointsForDiagonals))
    }
}
