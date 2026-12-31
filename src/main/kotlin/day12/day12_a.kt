package day12

import utils.asResource

fun main() {
//    val file = "day12/example.txt"
    val file = "day12/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val idx = lines.lastIndexOf("")
    val shapes = lines.subList(0, idx + 1)
        .chunked(5)
        .map { blockLines ->
            blockLines.drop(1).dropLast(1)
                .map { row ->
                    row.map {
                        when (it) {
                            '#' -> true
                            '.' -> false
                            else -> throw IllegalArgumentException()
                        }
                    }
                }
        }
    val areas = lines.subList(idx + 1, lines.size)
        .map { line ->
            val parts = line.split(": ")
            val wh = parts[0].split("x")
                .map { it.toInt() }
            val amounts = parts[1].split(" ").map { it.toInt() }
            Area(wh[0], wh[1], amounts)
        }

    println("Shapes")
    shapes.forEach { shape ->
        println(variants(shape).size)
    }
    println()

    println("Areas")
    val sizes = shapes.map {
        it.flatten().count { it }
    }
    areas.forEach { area ->
        val spaceRequired = area.amount.zip(sizes).map { [a, s] ->
            a * s
        }
        val spaceRequired2 = area.amount
            .map {
                it * 9
            }
        val fast = area.height * area.width >= spaceRequired2.sum() || area.width * area.height < spaceRequired.sum()
        println("" + area.height * area.width + " - " + spaceRequired.sum() + " - " + spaceRequired2.sum() + " - " + fast)
    }
    println()

    val quickFits = areas.map { area ->
        val minSpaceRequired = area.amount.zip(sizes)
            .map { [a, s] ->
                a * s
            }.sum()
        val maxSpaceRequired = area.amount.sum() * 9
        val areaSpace = area.width * area.height
        if (areaSpace >= maxSpaceRequired) {
            QuickFit.YES
        } else if (areaSpace < minSpaceRequired) {
            QuickFit.NO
        } else {
            QuickFit.MAYBE
        }
    }
    
    if(quickFits.any { it == QuickFit.MAYBE}) {
        throw IllegalStateException("No Quick Fit")
    }

    val result = quickFits.count { it == QuickFit.YES }

    println(result)
}

data class Area(
    val width: Int,
    val height: Int,
    val amount: List<Int>
)

enum class QuickFit {
    YES,
    NO,
    MAYBE
}

typealias Shape = List<List<Boolean>>

fun variants(shape: Shape): List<Shape> {
    return setOf(
        shape, flip(shape),
        rot(shape), flip(rot(shape)),
        rot(rot(shape)), flip(rot(rot(shape))),
        rot(rot(rot(shape))), flip(rot(rot(rot(shape)))),
    ).toList()
}

fun flip(shape: Shape): Shape {
    return listOf(
        shape[2],
        shape[1],
        shape[0]
    )
}

fun rot(shape: Shape): Shape {
    return listOf(
        listOf(shape[2][0], shape[1][0], shape[0][0]),
        listOf(shape[2][1], shape[1][1], shape[0][1]),
        listOf(shape[2][2], shape[1][2], shape[0][2]),
    )
}