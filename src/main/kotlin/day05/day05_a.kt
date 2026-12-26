package day05

import utils.asResource

fun main() {
//    val file = "day05/example.txt"
    val file = "day05/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val split = lines.indexOf("")
    val part1 = lines.subList(0, split)
    val part2 = lines.subList(split + 1, lines.size)

    val freshRanges = part1.map {
        val pieces = it.split("-")
        pieces[0].toLong()..pieces[1].toLong()
    }
    val ingredients = part2.map { it.toLong() }

    val result = ingredients
        .count { i ->
            freshRanges
                .any { r ->
                    i in r
                }
        }

    println(result)
}
