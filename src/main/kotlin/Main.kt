data class Person(
    val name: String,
    val age: Int
)

class PersonBuilder {
    private var name = ""
    private var age = 0

    fun setName(value: String): PersonBuilder {
        return this.apply {
            name = value
        }
    }

    fun setAge(value : Int) : PersonBuilder{
        return this.apply {
            age = value
        }
    }

    fun build() : Person{
        return Person(name, age)
    }
}

fun person(init : PersonBuilder.()-> Unit) : Person{
    return PersonBuilder().apply ( init ).build()
}

fun main() {
    val ayush = PersonBuilder()
        .setName("Ayush")
        .setAge(22)
        .build()

    println(ayush)
}