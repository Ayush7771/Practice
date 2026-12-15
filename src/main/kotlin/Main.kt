data class Person(
    val firstName : String,
    val lastName : String,
    val age : Int,
    val address : String
)

class PersonBuilder{
    var firstName : String = ""
    var lastName : String = ""
    var age : Int = 0
    var address : String = ""

    fun build() : Person = Person(firstName, lastName, age, address)

}

fun person(init : PersonBuilder.() -> Unit) : Person{
    return PersonBuilder().apply(init).build()
}

fun main() {
    val ayush = person {
        firstName = "Ayush"
        lastName = "Gupta"
        age = 22
        address = "Odisha"
    }

    println(ayush)
}