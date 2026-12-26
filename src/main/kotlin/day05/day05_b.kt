package day05

import utils.asResource
import kotlin.math.max
import kotlin.math.min

fun main() {
//    val file = "day05/example.txt"
    val file = "day05/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val split = lines.indexOf("")
    val part1 = lines.subList(0, split)

    val freshRanges = part1.map {
        val pieces = it.split("-")
        pieces[0].toLong()..pieces[1].toLong()
    }

    val allMerged = freshRanges.fold(emptyList<LongRange>()) { acc, new ->
        addRange(acc, new)
    }

    val result = allMerged.sumOf { it.last - it.first + 1 }

    println(result)
}

fun addRange(ranges: List<LongRange>, new: LongRange): List<LongRange> {
    val matchingIdx = ranges
        .indexOfFirst { r -> merge(r, new) != null }

    if(matchingIdx == -1) {
        return ranges.plus<LongRange>(new)
    } else {
        val withoutMatching = ranges.subList(0, matchingIdx) + ranges.subList(matchingIdx + 1, ranges.size)
        val merged = merge(ranges[matchingIdx],new)!!
        return addRange(withoutMatching, merged)
    }
}

fun merge(a: LongRange, b: LongRange): LongRange? {
    return if(b.first in a || a.first in b) {
        LongRange(min(a.first, b.first), max(a.last, b.last))
    } else {
        null;
    }
}