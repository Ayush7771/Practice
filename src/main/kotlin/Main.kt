fun main() {
    val person = Person.Builder()
        .setFirstName("Ayush")
        .build()
}

class Person private constructor(
    val firstName : String,
    val lastName : String,
    val age : Int,
    val address : String

){
    class Builder{
        var firstName : String = ""
        var lastName : String = ""
        var age : Int = 0
        var address : String = ""

        fun setFirstName(firstName: String) : Builder{
            this.firstName = firstName
            return this
        }

        fun setLastName(lastName: String) : Builder{
            this.lastName = lastName
            return this
        }

        fun setAge(age : Int): Builder{
            this.age= age
            return this
        }

        fun setAddress(address: String): Builder{
            this.address = address
            return this
        }

        fun build(): Person{
            return Person(this.firstName, lastName, age, address)
        }
    }
}