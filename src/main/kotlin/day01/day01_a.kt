package day01

import utils.asResource

fun main() {
//    val file = "day01/example.txt"
    val file = "day01/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val result = lines
        .map { line ->
            if(line.startsWith("L")) {
                -(line.drop(1).toInt())
            } else {
                line.drop(1).toInt()
            }
        }.scan(50) { acc, i ->
            (acc + i) % 100
        }
        .count { it == 0 }

    println(result)
}

