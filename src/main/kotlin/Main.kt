fun main() {
    val cost = calculateDeliveryCost(10.0)(20.0)("standard")
    println(cost)
}

fun calculateDeliveryCost(weight: Double): (Double) -> (String) -> Double {
    return { distance ->
        { type ->
            val baseCost = if (type == "standard") 5.0 else 10.0
            val weightCost = weight * 0.5
            val distanceCost = distance * 0.3
            baseCost + weightCost + distanceCost
        }
    }
}