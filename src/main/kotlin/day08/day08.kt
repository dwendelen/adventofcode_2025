package day08

data class Point(val x: Long, val y: Long, val z: Long) : Comparable<Point> {
    override operator fun compareTo(bb: Point): Int {
        val aa = this
        return if (aa.x == bb.x) {
            if (aa.y == bb.y) {
                aa.z.compareTo(bb.z)
            } else {
                aa.y.compareTo(bb.y)
            }
        } else {
            aa.x.compareTo(bb.x)
        }
    }
}

fun cross(a: List<Point>, b: List<Point>): List<Pair<Point, Point>> {
    return a.flatMap { aa ->
        b.flatMap { bb ->
            if (aa > bb) {
                listOf(aa to bb)
            } else {
                emptyList()
            }
        }
    }
}