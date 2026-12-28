package day08

import utils.asResource

fun main() {
//    val file = "day08/example.txt"
    val file = "day08/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val points = lines.map { line ->
        val longs = line.split(',')
            .map { it.toLong() }
        Point(longs[0], longs[1], longs[2])
    }

    val cross = cross(points, points)
    val closestConnections = cross
        .map { pair ->
            val dist =
                (pair.first.x - pair.second.x) * (pair.first.x - pair.second.x) +
                        (pair.first.y - pair.second.y) * (pair.first.y - pair.second.y) +
                        (pair.first.z - pair.second.z) * (pair.first.z - pair.second.z)
            pair to dist
        }
        .sortedBy { it.second }
        .map { it.first }

    var boxes = points.map { Box(it, it) }
    var lastConnection: Pair<Point, Point>? = null
    closestConnections.forEach { connection ->
        if(lastConnection != null) {
            return@forEach
        }
        val prime1 = boxes.first { it.point == connection.second }.prime
        val prime2 = boxes.first { it.point == connection.first }.prime
        if(prime1 != prime2) {
            val [oldPrime, newPrime] = if(prime1 < prime2) {
                prime1 to prime2
            } else {
                prime2 to prime1
            }
            boxes = boxes.map { b ->
                if (b.prime == oldPrime) {
                    b.copy(prime = newPrime)
                } else {
                    b
                }
            }
            if(boxes.all { it.prime == newPrime}) {
                lastConnection = connection
            }
        }
    }

    val result = lastConnection!!.first.x * lastConnection!!.second.x

    println(result)
}

data class Box(val point: Point, var prime: Point)