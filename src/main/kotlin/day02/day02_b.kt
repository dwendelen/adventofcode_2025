package day02

import utils.asResource

fun main() {
//    val file = "day02/example.txt"
    val file = "day02/input.txt"

    val line = file.asResource()
        .readText()

    val result = line.split(",")
        .flatMap {
            val (s, e) = it.split("-")
            (s.toLong() .. e.toLong())
        }
        .filter {
            val str = it.toString()
            divisors(str.length).any { d ->
                val step = str.length / d
                val pieces = str.windowed(step, step)
                pieces.all { p -> p == pieces[0] }
            }
        }
        .sum()

    println(result)
}

fun divisors(nb: Int): List<Int> {
    return when(nb) {
        0 -> throw IllegalArgumentException()
        1 -> emptyList()
        2 -> listOf(2)
        3 -> listOf(3)
        4 -> listOf(2, 4)
        5 -> listOf(5)
        6 -> listOf(2, 3, 6)
        7 -> listOf(7)
        8 -> listOf(2, 4, 8)
        9 -> listOf(3, 9)
        10 -> listOf(2, 5, 10)
        else -> throw IllegalArgumentException()
    }
}

