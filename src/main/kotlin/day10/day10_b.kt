package day10

import utils.asResource

fun main() {
//    val file = "day10/example.txt"
    val file = "day10/input.txt"

    val lines = file.asResource()
        .readText()
        .lines()

    val machines = lines
        .map { line ->
            val idx1 = line.indexOf("]")
            val idx2 = line.indexOf("{")

            val buttons = line.substring(idx1 + 2, idx2 - 1)
                .split(" ")
                .map { piece ->
                    piece.drop(1).dropLast(1)
                        .split(",")
                        .map { it.toInt() }
                }
            val target = line.substring(idx2 + 1, line.length - 1)
                .split(",")
                .map { it.toInt() }
            MachineB(target, buttons)
        }

    val result = machines
        .map({ machine ->
            val matrix = machine.target.mapIndexed { idx, t ->
                val smallMatrix = machine.buttons.map { button ->
                    if (idx in button) {
                        1L
                    } else {
                        0L
                    }
                }
                smallMatrix
            }
//            println("------------------------")
            val [redMatrix, redSol] = reduce(matrix, machine.target.map { it.toLong() })

//            print(redMatrix, redSol)

            if (redMatrix.mapIndexed { r, row -> row.all { it == 0L } && redSol[r] != 0L }.any { it }) {
                throw IllegalStateException("Assumption broken")
            }

            val cutoff = redMatrix.indexOfFirst { it.all { it == 0L } }
            val matrix2 = if (cutoff == -1) {
                redMatrix
            } else {
                redMatrix.take(cutoff)
            }
            val sol2 = if (cutoff == -1) {
                redSol
            } else {
                redSol.take(cutoff)
            }
//            print(matrix2, sol2)
            val restMatrix = matrix2.map {
                it.drop(matrix2.size)
            }
            val transposed = restMatrix[0].indices
                .map { c ->
                    restMatrix.map { it[c] }
                }
            val diagonal = matrix2.mapIndexed { r, row ->
                row[r]
            }
            val max = machine.target.max().toLong()
            
            fun solve(matrix: List<List<Long>>, sol: List<Long>): Long {
                return if(matrix.isEmpty()) {
                    sol.zip(diagonal).sumOf { [s, d] ->
                        if(s % d == 0L) {
                            val res = s / d
                            if(res < 0) {
                                max + 1
                            } else {
                                res
                            }
                        } else {
                            max + 1
                        }
                    }
                } else {
                    val head = matrix.first()
                    val tail = matrix.drop(1)
                    (0L..max).minOf { amount ->
                        val newSol = sol.zip(head).map { [s, h] ->
                            s - h * amount
                        }
                        amount + solve(tail, newSol)
                    }
                }
            }
            
            val res = solve(transposed, sol2)
            res
        }).sum()

    println(result)
}

private fun print(
    redMatrix: List<List<Long>>,
    redSol: List<Long>
) {
    val padding = redMatrix.maxOf { it.maxOf { it.toString().length } }
    redMatrix.forEachIndexed { r, row ->
        row.forEachIndexed { c, v ->
            print(v.toString().padStart(padding, ' '))
            print(" ")
        }
        print("| ")
        print(redSol[r])
        println()
    }
    println()
}

data class MachineB(
    val target: List<Int>,
    val buttons: List<List<Int>>
)

fun reduce(matrix: List<List<Long>>, sol: List<Long>): Pair<List<List<Long>>, List<Long>> {
    val mutableMatrix = matrix.map {
        it.toMutableList()
    }.toMutableList()
    val mutableSol = sol.toMutableList()
    gaussianElimination2(mutableMatrix, mutableSol)
    return Pair(mutableMatrix, mutableSol)
}

fun gaussianElimination2(matrix: MutableList<MutableList<Long>>, sol: MutableList<Long>) {
    val rows = matrix.size
    val cols = matrix[0].size
    var spilRow = 0
    var spilCol = 0
    while (spilRow < rows && spilCol < cols) {
//        print(matrix, sol)
        var idx = spilRow
        while (idx < rows && matrix[idx][spilCol] == 0L) {
            idx++
        }
        if (idx == rows) {
            // Not allowed for normal matrices!
            idx = spilCol
            while (idx < cols && matrix[spilRow][idx] == 0L) {
                idx++
            }
            if (idx == cols) {
                return
//                throw IllegalStateException("Assumption broken")
            }
            for (r in 0 until rows) {
                val tmp = matrix[r][spilCol]
                matrix[r][spilCol] = matrix[r][idx]
                matrix[r][idx] = tmp
            }
            continue
        }

        if (idx != spilRow) {
            val tmp = matrix[spilRow]
            matrix[spilRow] = matrix[idx]
            matrix[idx] = tmp
            val tmp2 = sol[spilRow]
            sol[spilRow] = sol[idx]
            sol[idx] = tmp2
            continue
        }
        for (r in 0 until rows) {
            if (r != spilRow) {
                for (c in /*spilCol + 1*/ 0 until cols) {
                    if (c != spilCol) {
                        matrix[r][c] = matrix[r][c] * matrix[spilRow][spilCol] - matrix[r][spilCol] * matrix[spilRow][c]
                    }
                }
                sol[r] = sol[r] * matrix[spilRow][spilCol] - matrix[r][spilCol] * sol[spilRow]
                matrix[r][spilCol] = 0
            }
        }
        spilRow++
        spilCol++
    }
}

