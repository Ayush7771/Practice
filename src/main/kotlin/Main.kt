data class Person(var name: String, var age: Int)

fun main() {
    val person = Person("Ayush", 22)

    val result = person.apply {
        age += 3
    }.also {
        it.name = it.name.uppercase()
    }.run {
        age * 2
    }.let {
        it + 10
    }

    println(person)
    println(result)
}