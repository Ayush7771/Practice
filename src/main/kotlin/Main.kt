fun main() {
    println(calculateTotalPrice(120.0)(30.0))
}

fun calculateTotalPrice(price: Double): (Double) -> Double {
    return { price - (price * it / 100.0) }
}