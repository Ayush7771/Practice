@DslMarker
annotation class BillDsl
data class Bill(val customerName : String, val items : List<Item>){
    fun total() : Int = items.sumOf {
        it.price * it.quantity
    }
}
data class Item(val name: String, val price: Int, val quantity: Int)

@BillDsl
class BillBuilder {
    var customerName: String = ""

    private val items = mutableListOf<Item>()

    fun item(init: ItemBuilder.() -> Unit) {
        ItemBuilder().apply(init).build().also {
            items.add(it)
        }
    }

    fun build() : Bill{
        return Bill(customerName, items.toList())
    }

}

@BillDsl
class ItemBuilder {
    var name = ""
    var price = 0
    var quantity = 0

    fun build(): Item {
        return Item(name, price, quantity)
    }
}


fun buildBill(init: BillBuilder.() -> Unit): Bill {
    return BillBuilder().apply(init).build()
}


fun main() {
    val bill = buildBill {
        customerName = "Rahul"

        item {
            name = "Photocopy"
            price = 2
            quantity = 50
        }

        item {
            name = "Lamination"
            price = 30
            quantity = 2
        }

        item {
            name = "Passport Photo"
            price = 80
            quantity = 1
        }
    }

    println(bill.customerName)
    println(bill.items.size)
    println(bill.items[1].name)
    println(bill.total())
}