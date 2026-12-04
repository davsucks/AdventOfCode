package org.example

import java.io.File

fun main() {
//    DayThree.partOne()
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
    )

    data class Vector(
        val x: Int,
        val y: Int,
    ) {
        fun rotate90Degrees() = Vector(-y, x)

        fun rotate180Degrees() = rotate90Degrees().rotate90Degrees()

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

    fun countBoxesAndDiagonals(
        map: Map,
        rowIdx: Int,
        colIdx: Int,
    ): Int {
        val rowLength = map[0].size
        val rangeToCheck = rowLength - 1
        var boxes = 0
        ((colIdx + 1)..rangeToCheck).forEach { curColIdx ->
            (rowIdx..rangeToCheck).forEach { curRowIdx ->
                if (map[curRowIdx][curColIdx].isTree()) {
                    // found one corner, calculate vector from original cell to here
                    val difference = Vector(curColIdx - colIdx, curRowIdx - rowIdx)
                    // check if other two corners are trees by doing *math*
                    val bottomRightCorner = difference + difference.rotate90Degrees()
                    val bottomLeftCorner = bottomRightCorner + difference.rotate180Degrees()
                    val currentPoint = Point(colIdx, rowIdx)

                    val bottomRightIsTree = isTree(map, currentPoint, bottomRightCorner)
                    val bottomLeftIsTree = isTree(map, currentPoint, bottomLeftCorner)

                    if (bottomRightIsTree && bottomLeftIsTree) {
                        boxes += 1
                    }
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
                val isATree = map[rowIdx][colIdx].isTree()
                val isOnRightSideOfMap = colIdx + 1 == width
                val isOnBottomOfMap = rowIdx + 1 == height
                val isInsideOfMap = !(isOnRightSideOfMap || isOnBottomOfMap)
                if (isATree && isInsideOfMap) {
                    boxCount.add(countBoxesAndDiagonals(map, rowIdx, colIdx))
                }
            }
        }
        println(boxCount.sum())
    }
}
