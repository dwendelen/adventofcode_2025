package day09

import utils.asResource
import kotlin.math.abs

fun main() {
//    val file = "day09/example.txt"
    val file = "day09/input.txt"
    
    val lines = file.asResource()
        .readText()
        .lines()

    val points = lines.map { line ->
        val longs = line.split(',')
            .map { it.toLong() }
        Point(longs[0], longs[1])
    }

    val cross = cross(points, points)
    val result = cross.map { [a, b] ->
        (abs(a.x - b.x) + 1) * (abs(a.y - b.y) + 1)
    }.max()

    println(result)
}


