fun main() {
    getCityDescription(User(Address("Mumbai")))
    getCityDescription(User(null))
    getCityDescription(User(Address(null)))
    getCityDescription(null)
}

fun getCityDescription(user: User?) {
    user?.let {
        it.address?.let { address ->
            address.city?.let { city ->
                println("City: ${city.uppercase()} (length: ${city.length})")
            } ?: println("No city")
        } ?: println("No address")
    } ?: println("No user")
}

class User(val address: Address?)

class Address(val city: String?)