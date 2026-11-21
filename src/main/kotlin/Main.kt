fun main(){
    val list = mutableListOf("Ayush", "Kotlin")

    with(list){
        this.add("Coding")
        println(this)
    }
}