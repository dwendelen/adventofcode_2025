package day10

import utils.asResource

fun main() {
    // No button is pressed twice, because that causes a loop
    
//    val file = "day10/example.txt"
    val file = "day10/input.txt"
    
    val lines = file.asResource()
        .readText()
        .lines()

    val machines = lines
        .map { line ->
            val idx1 = line.indexOf("]")
            val idx2 = line.indexOf("{")
            val target = line.substring(1, idx1)
                .map { ch ->
                    when(ch) {
                        '.' -> false
                        '#' -> true
                        else -> throw IllegalStateException("Unknown target character $ch")
                    }
                }
            val buttons = line.substring(idx1 + 2, idx2 - 1)
                .split(" ")
                .map { piece -> 
                    piece.drop(1).dropLast(1)
                        .split(",")
                        .map { it.toInt() }
                }
            MachineA(target, buttons)
        }
    
    val result = machines
        .map( { machine ->
            var todo: List<StateA> = listOf(StateA( 0,machine.target.map { false }))
            var visited: Set<List<Boolean>> = emptySet()
            while(todo.isNotEmpty()) {
                val state = todo.first()
                todo = todo.drop(1)
                
                if(state.state in visited) {
                    continue
                }
                visited = visited.plus<List<Boolean>>(state.state)
                
                if(machine.target == state.state) {
                    return@map state.depth
                } else {
                    val extraStates = machine.buttons.map { button ->
                        val newState = state.state
                            .mapIndexed { idx, bool ->
                                if (idx in button) {
                                    !bool
                                } else {
                                    bool
                                }
                            }

                        StateA(state.depth + 1, newState)
                    }
                    todo = todo + extraStates
                }
            }
            return@map Long.MAX_VALUE
        }).sum()
    
    println(result)
}

data class MachineA(
    val target: List<Boolean>,
    val buttons: List<List<Int>>,
)

data class StateA(
    val depth: Long, 
    val state: List<Boolean>,
)