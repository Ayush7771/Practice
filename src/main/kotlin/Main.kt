fun main() {
    val str : String? = "Ayush"

    val list = mutableListOf("Ayush", "Kotlin")

    val length : Int? = str?.let {
        println("let() called on $it")
        processNonNullString(str)
        it.length
    }

    println(length)

    val modifiedItem = list.first().let {
        println(it)
        it
    }.uppercase()

    println(modifiedItem)
}

fun processNonNullString(i : String){

}