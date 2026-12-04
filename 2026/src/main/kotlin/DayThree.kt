package org.example

import java.io.File

fun main() {
    DayThree.partOne()
    DayThree.partTwo()
}

object DayThree {
    typealias Map = List<List<Char>>

    fun readInput(file: String): List<String> = File("input/$file").readLines()

    fun readTestInput(): List<String> = readInput("day_three_test.txt")

    fun readFullInput(): List<String> = readInput("day_three.txt")

    fun parseInput(inputFn: () -> List<String>): Map =
        inputFn()
            .filter { it.isNotEmpty() }
            .map { it.toList() }

    fun Char.isTree() = this == '#'

    fun countBoxes(
        map: Map,
        rowIdx: Int,
        colIdx: Int,
    ): Int {
        val rowLength = map[0].size
        val rangeToCheck = rowLength - 1
        val height = map.size
        var boxes = 0
        ((colIdx + 1)..rangeToCheck).forEach { curColIdx ->
            // scan the rest of the row for trees
            if (map[rowIdx][curColIdx].isTree()) {
                val currentBoxWidth = curColIdx - colIdx
                val bottomRowIdx = rowIdx + currentBoxWidth
                val boxExtendsPastBottom = rowIdx + currentBoxWidth >= height
                if (boxExtendsPastBottom) return@forEach
                val bottomLeftIsTree = map[bottomRowIdx][colIdx].isTree()
                val bottomRightIsTree = map[bottomRowIdx][curColIdx].isTree()
                if (bottomLeftIsTree && bottomRightIsTree) {
                    boxes += 1
                }
            }
        }
        return boxes
    }

    fun partOne() {
        val map = parseInput(DayThree::readFullInput)
        val width = map[0].size
        val height = map.size
        val boxCount = mutableListOf<Int>()
        map.forEachIndexed { rowIdx, row ->
            row.forEachIndexed { colIdx, _ ->
                val isATree = map[rowIdx][colIdx].isTree()
                val isOnRightSideOfMap = colIdx + 1 == width
                val isOnBottomOfMap = rowIdx + 1 == height
                val isInsideOfMap = !(isOnRightSideOfMap || isOnBottomOfMap)
                if (isATree && isInsideOfMap) {
                    boxCount.add(countBoxes(map, rowIdx, colIdx))
                }
            }
        }
        println(boxCount.sum())
    }

    data class Point(
        val x: Int,
        val y: Int,
    ) {
        operator fun minus(other: Point): Vector = Vector(x - other.x, y - other.y)
    }

    data class Vector(
        val x: Int,
        val y: Int,
    ) {
        fun rotate90Degrees() = Vector(-y, x)

        operator fun plus(other: Vector) = Vector(x + other.x, y + other.y)
    }

    // applies the vector to the point and returns true if the resulting cell is a tree, and false if not
    fun isTree(
        map: Map,
        point: Point,
        vector: Vector,
    ): Boolean =
        try {
            map[point.y + vector.y][point.x + vector.x].isTree()
        } catch (_: IndexOutOfBoundsException) {
            false
        }

    // given the origin and the origin + offset are trees,
    // will check if remaining two cells in the square are trees
    fun isTreeSquare(
        map: Map,
        origin: Point,
        offset: Vector,
    ): Boolean {
        // check if other two corners are trees by doing *math*
        val isBottomRightTree = isTree(map, origin, offset + offset.rotate90Degrees())
        val isBottomLeftTree = isTree(map, origin, offset.rotate90Degrees())
        return isBottomRightTree && isBottomLeftTree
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

    operator fun Map.get(point: Point): Char = this[point.y][point.x]

    fun countBoxesAndDiagonals(
        map: Map,
        origin: Point,
        pointIterator: Iterator<Point>,
    ): Int {
        var boxes = 0
        while (pointIterator.hasNext()) {
            val nextPoint = pointIterator.next()
            if (map[nextPoint].isTree()) {
                // found one corner, calculate vector from original cell to here
                val difference = nextPoint - origin
                if (isTreeSquare(map, origin, difference)) {
                    boxes += 1
                }
            }
        }
        return boxes
    }

    fun partTwo() {
        val map = parseInput(DayThree::readFullInput)
        val width = map[0].size
        val height = map.size
        val boxCount = mutableListOf<Int>()
        map.forEachIndexed { rowIdx, row ->
            row.forEachIndexed { colIdx, _ ->
                val origin = Point(colIdx, rowIdx)
                val isATree = map[origin].isTree()
                val isOnRightSideOfMap = colIdx + 1 == width
                val isOnBottomOfMap = rowIdx + 1 == height
                val isInsideOfMap = !(isOnRightSideOfMap || isOnBottomOfMap)
                if (isATree && isInsideOfMap) {
                    boxCount.add(countBoxesAndDiagonals(map, origin, generatePointsForDiagonals(map, origin)))
                }
            }
        }
        println(boxCount.sum())
    }
}
