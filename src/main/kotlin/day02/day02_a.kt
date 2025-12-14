package day02

import utils.asResource

fun main() {
//    val file = "day02/example.txt"
    val file = "day02/input.txt"

    val line = file.asResource()
        .readText()

    val result = line.split(",")
        .map {
            val (s, e) = it.split("-")
            (s.toLong() .. e.toLong())
        }
        .sumOf { range ->
            range.sumOf {
                val str = it.toString()
                val p1 = str.substring(0, str.length / 2)
                val p2 = str.substring(str.length / 2, str.length)
                if(p1 == p2) {
                    it
                } else {
                    0
                }
            }
        }
    println(result)
}

