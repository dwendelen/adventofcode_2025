package day11

import utils.asResource

fun main() {
//    val file = "day11/example2.txt"
    val file = "day11/input.txt"
    
    val lines = file.asResource()
        .readText()
        .lines()

    val devices = lines.associate { line ->
        val pieces = line.split(" ")
        pieces.first().dropLast(1) to pieces.drop(1)
    }

    val cache = mutableMapOf<Pair<String, String>, Long>()

    fun solve(from: String, to: String): Long {
        if((from to to) in cache) {
            return cache[(from to to)]!!
        }
        if(from == to) {
            return 1L
        }
        if (from == "out") {
            return 0
        }
        val res = devices[from]!!.sumOf {
            solve(it, to)
        }
        cache[from to to] = res
        return res
    }

    val fftdac = solve("fft", "dac")
    val dacfft = solve("dac", "fft")

    val result = if(fftdac == 0L) {
        val srvdac = solve("svr", "dac")
        val fft = solve("fft", "out")
        srvdac * dacfft * fft
    } else {
        val srvfft = solve("svr","fft")
        val dacout = solve("dac", "out")
        srvfft * fftdac * dacout
    }
    
    println(result)
}

