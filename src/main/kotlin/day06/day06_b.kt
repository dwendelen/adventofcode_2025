package day06

import utils.asResource

fun main() {
//    val file = "day06/example.txt"
    val file = "day06/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val ops = lines.last().split(" ")
        .filter { it.isNotBlank() }
        .map { op ->
            when (op) {
                "*" -> 1L to { a: Long, b: Long -> a * b }
                "+" -> 0L to { a: Long, b: Long -> a + b }
                else -> throw IllegalArgumentException()
            }
        }

    var acc = 0L
    var list = emptyList<Long>()
    var i = 0
    var num = 0L
    for (col in lines.first().indices) {
        for (row in 0 until (lines.size - 1)) {
            if(lines[row][col] != ' ') {
                num = 10 * num + lines[row][col].digitToInt()
            }
        }
        
        if(num == 0L) {
            val res = list.fold(ops[i].first, ops[i].second)
            acc += res
            list = emptyList()
            i++
        } else {
            list += num
            num = 0
        }
    }
    val res = list.fold(ops[i].first, ops[i].second)
    acc += res
    

    println(acc)
}
