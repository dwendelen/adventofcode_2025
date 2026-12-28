package day09

import utils.asResource
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

fun main() {
    // 0,0 -> 2,0
    println(mapOuter(Point(0,0), Point(1,0)))
    // 1,0 -> 1,2
    println(mapOuter(Point(0,0), Point(0,1)))
    // 1,1 -> -1,1
    println(mapOuter(Point(0,0), Point(-1,0)))
    // 0,1 -> 0,-1
    println(mapOuter(Point(0,0), Point(0,-1)))
    
    // High level idea: if the square crosses a borderline, then there is problem.
    // Challenge: the coordinates are tiles, we need the correct border (up, down, left, right)
    // Assumption: we go Counter Clock Wise (CCW)
    // Assumption: every tile is a corner
    // For tile (4, 9) the top left is (4, 9), bottom right (5, 10)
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
    val shiftedPoints = points.drop(1) + points.first()
    val segments = points.zip(shiftedPoints)
        .map { [f, t] -> 
            mapOuter(f, t)
        }

    val cross = cross(points, points)
    val result = cross.map { [a, b] ->
        val minX = min(a.x, b.x)
        val maxX = max(a.x, b.x)
        val minY = min(a.y, b.y)
        val maxY = max(a.y, b.y)
        
        val boxSegments = listOf(
            mapInner(Point(minX, minY), Point(maxX, minY)),
            mapInner(Point(maxX, minY), Point(maxX, maxY)),
            mapInner(Point(maxX, maxY), Point(minX, maxY)),
            mapInner(Point(minX, maxY), Point(minX, minY))
        )
        
        val valid = segments.none { a ->
            boxSegments.any { b ->
                a.crosses(b)
            }
        }

        if(valid) {
            val area = (maxX - minX + 1) * (maxY - minY + 1)
            area
        } else {
            0
        }
    }.max()

    println(result)
}

data class Line(val from: Point, val to: Point) {
    fun crosses(other: Line): Boolean {
        if((from.x == to.x) == (other.from.x == other.to.x)) {
            // parallel
            return false
        }
        
        val [x1, x, x2, y1, y, y2] =
            if(from.x == to.x) {
                Tuple6(other.from.x, this.from.x, other.to.x, this.from.y, other.from.y, this.to.y)
            } else {
                Tuple6(this.from.x, other.from.x, this.to.x, other.from.y, this.from.y, other.to.y)
            }
        
        val minX = min(x1, x2)
        val maxX = max(x1, x2)
        val minY = min(y1, y2)
        val maxY = max(y1, y2)
        
        return minX < x && x < maxX && minY < y && y < maxY
    }
}

fun mapOuter(f: Point, t: Point): Line {
    val xx = t.x - f.x
    val dx = if(xx == 0L) 0 else xx / abs(xx)
    val yy = t.y - f.y
    val dy = if(yy == 0L) 0 else yy / abs(yy)
    val fx = (2 * f.x + 1 - dx + dy) / 2
    val fy = (2 * f.y + 1 - dx - dy) / 2
    val tx = (2 * t.x + 1 + dx + dy) / 2
    val ty = (2 * t.y + 1 - dx + dy) / 2
    return Line(Point(fx, fy), Point(tx, ty))
}

fun mapInner(f: Point, t: Point): Line {
    val xx = t.x - f.x
    val dx = if(xx == 0L) 0 else xx / abs(xx)
    val yy = t.y - f.y
    val dy = if(yy == 0L) 0 else yy / abs(yy)
    val fx = (2 * f.x + 1 + dx - dy) / 2
    val fy = (2 * f.y + 1 + dx + dy) / 2
    val tx = (2 * t.x + 1 - dx - dy) / 2
    val ty = (2 * t.y + 1 + dx - dy) / 2
    return Line(Point(fx, fy), Point(tx, ty))
}

data class Tuple6(val a: Long, val b: Long, val c: Long, val d: Long, val e: Long, val f: Long)