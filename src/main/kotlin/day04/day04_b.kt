package day04

import utils.asResource

fun main() {
//    val file = "day04/example.txt"
    val file = "day04/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val rolls = lines.flatMapIndexed { row, line ->
        line.flatMapIndexed { col, ch ->
            if (ch == '@') {
                listOf(row to col)
            } else {
                emptyList()
            }
        }
    }.toSet()

    val result = rollsRemoved(rolls)

    println(result)
}

fun rollsRemoved(rolls: Set<Pair<Int, Int>>): Int {
    val toRemove = rolls
        .filter {
            val rollsAround = it.neighbours()
                .count { n -> n in rolls }
            rollsAround < 4
        }
        .toSet()
    if (toRemove.isEmpty()) {
        return 0
    } else {
        val newRolls = rolls - toRemove
        return rollsRemoved(newRolls) + toRemove.size
    }
}

private fun Pair<Int, Int>.neighbours(): List<Pair<Int, Int>> {
    return listOf(
        this.first - 1 to this.second - 1,
        this.first - 1 to this.second,
        this.first - 1 to this.second + 1,
        this.first + 0 to this.second - 1,
        this.first + 0 to this.second + 1,
        this.first + 1 to this.second - 1,
        this.first + 1 to this.second,
        this.first + 1 to this.second + 1,
    )
}
