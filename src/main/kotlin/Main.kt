import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val s = scanner.next()
    val n = scanner.nextInt()

    if (n > s.length){
        println(s)
    } else {
        val last = s.substring(range = 0..<n)
        val first = s.substring(n)
        println(first + last)
    }

}