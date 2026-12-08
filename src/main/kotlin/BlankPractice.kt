fun main() {
    val map = mutableMapOf<String, Int>(
        "Ayush" to 100,
        "Khushi" to 50,
        "Anushka" to 150
    )
    println("max - ${map.maxBy { it.value }.key}")
}