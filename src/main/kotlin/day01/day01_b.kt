package day01

import utils.asResource

fun main() {
//    val file = "day01/example.txt"
    val file = "day01/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    var pos = 50
    var acc = 0

    lines
        .map { line ->
            if(line.startsWith("L")) {
                -(line.drop(1).toInt())
            } else {
                line.drop(1).toInt()
            }
        }
        .forEach {
            val (times, dir) = if(it < 0) {
                Pair(1..-it, -1)
            } else {
                Pair(1..it, 1)
            }
            times.forEach { _ ->
                pos = (pos + dir).mod(100)
                if(pos == 0) {
                    acc++
                }
            }
        }

    println(acc)
}

