package day03

fun biggest(list: List<Int>, size: Int): String? {
    if(size == 0) {
        return ""
    }
    for (i in (9 downTo 0)) {
        val idx = list.indexOf(i)
        if(idx != -1) {
            val sub = biggest(list.subList(idx + 1, list.size), size - 1)
            if(sub != null) {
                return "" + i + sub
            }
        }
    }
    return null
}
