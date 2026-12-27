package day07

import utils.asResource

var cache = mapOf<Pair<Int, Int>, Long>()

fun main() {
//    val file = "day07/example.txt"
    val file = "day07/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val idx = lines.first().indexOf("S")
    
    val result = count(lines, 1, idx)

    println(result)
}

private fun count(lines: List<String>, row: Int, col: Int): Long {
    val found = cache[row to col]
    if(found != null) {
        return found
    }
    val res = if(row >= lines.size) {
         1L
    } else if(lines[row][col] == '^') {
        count(lines, row + 1, col - 1) +
        count(lines, row + 1, col + 1)
    } else {
        count(lines, row + 1, col)
    }
    cache += (row to col) to res
    return res
}