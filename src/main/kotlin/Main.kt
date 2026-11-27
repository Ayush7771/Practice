fun main() {
    println(checkout(ShoppingCart()))
}

fun checkout(cart : ShoppingCart) : String{
    with(cart){
        addItem("Pen", 10)
        addItem("Book", 50)
        addItem("Bag", 200)

        discountPercent = 10

        return "Items: ${items.size} | Total: ${applyDiscount()} | Discount: $discountPercent%"
    }

}

class ShoppingCart{
    val items = mutableListOf<Pair<String, Int>>()

    var discountPercent = 0

    fun addItem(name : String, price : Int) = items.add(Pair(name, price))

    fun totalBeforeDiscount() : Int = items.sumOf {it.second}

    fun applyDiscount() : Int{
        return (totalBeforeDiscount() - (totalBeforeDiscount() * discountPercent / 100))
    }
}