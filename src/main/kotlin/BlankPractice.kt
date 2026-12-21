fun calculate(x: Int, operation: (Int) -> Int): Int {
    return operation(operation(x))
}

fun main() {
    var count = 0

    val result = calculate(5) {
        count++
        it + count
    }

    println(result)
    println(count)
}