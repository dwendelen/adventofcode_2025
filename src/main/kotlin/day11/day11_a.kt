package day11

import utils.asResource

fun main() {
//    val file = "day11/example1.txt"
    val file = "day11/input.txt"
    
    val lines = file.asResource()
        .readText()
        .lines()

    val devices = lines.associate { line ->
        val pieces = line.split(" ")
        pieces.first().dropLast(1) to pieces.drop(1)
    }
    
    fun solve(device: String): Long {
        if(device == "out") {
            return 1
        }
        return devices[device]!!.sumOf { 
            solve(it)
        }
    }

    val result = solve("you")
    println(result)
}

