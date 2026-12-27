package day06

import utils.asResource

fun main() {
//    val file = "day06/example.txt"
    val file = "day06/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val numbers = lines
        .dropLast(1)
        .map { line ->
            line.split(" ")
                .filter { it.isNotBlank() }
                .map { it.toLong() }
        }
    val ops = lines.last().split(" ")
        .filter { it.isNotBlank() }
        .map { op ->
            when (op) {
                "*" -> 1L to { a: Long, b: Long -> a * b }
                "+" -> 0L to { a: Long, b: Long -> a + b }
                else -> throw IllegalArgumentException()
            }
        }

    val calculated = ops.mapIndexed { index, [val id, val op] ->
        numbers
            .map { it[index] }
            .fold(id, op)
    }

    val result = calculated.sum()

    println(result)
}
