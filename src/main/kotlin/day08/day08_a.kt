package day08

import utils.asResource

fun main() {
//    val file = "day08/example.txt"
//    val n = 10
    val file = "day08/input.txt"
    val n = 1000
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
        .take(n)
        .map { it.first }

    val boxesInvolved = closestConnections.flatMap {
        listOf(it.first, it.second)
    }.toSet()


    val circuits = boxesInvolved
        .map { findPrime(closestConnections, it) }
        .groupBy { it }
        .map { it.value.size }

    val best3 = circuits
        .sorted()
        .takeLast(3)
    
    val result = best3
        .fold(1L) {a, b -> a * b}
    
    // 11220 is too low
    println(result)
}



private fun findPrime(connections: List<Pair<Point, Point>>, point: Point): Point {
    var todo = setOf(point)
    var done = emptySet<Point>()
    while(todo.isNotEmpty()) {
        val chosen = todo.first()
        todo = todo - chosen
        if(chosen !in done) {
            done = done + chosen
            todo += connections
                .filter {
                    it.second == chosen || it.first == chosen
                }
                .flatMap { listOf(it.first, it.second) }
        }
    }
    return done.max()
}
