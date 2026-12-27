package day07

import utils.asResource

fun main() {
//    val file = "day07/example.txt"
    val file = "day07/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val idx = lines.first().indexOf("S")
    
    val result = count(lines, 1, setOf(idx))

    println(result)
}

private fun count(lines: List<String>, row: Int, cols: Set<Int>): Int {
    if(row >= lines.size) {
        return 0
    }
    val hitCols = cols.filter {
        lines[row][it] == '^'
    }
    
    val addedCols = hitCols.flatMap { listOf(it - 1, it + 1) }
    
    val newCols = cols - hitCols + addedCols
    
    return hitCols.count() + count(lines, row + 1, newCols)
}