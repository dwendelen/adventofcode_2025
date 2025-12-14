package day03

import utils.asResource

fun main() {
//    val file = "day03/example.txt"
    val file = "day03/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val batteries = lines.map {
        it.map { c -> c.digitToInt() }
    }

    val result = batteries.sumOf {
        biggest(it, 2)!!.toLong()
    }

    println(result)
}
