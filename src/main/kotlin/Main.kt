fun main() {
    println(calculatePrice(100.0, 20.0))
}

fun calculatePrice(price : Double, discount : Double): Double{
    return price - (price * (discount / 100.0))
}