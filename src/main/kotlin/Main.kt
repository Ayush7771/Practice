class MultiportService(var url : String, var port : Int){
    fun prepareRequest(): String {
        return "Default Request"
    }

    fun query(request : String): String{
        return "Request for query $request"
    }
}

fun main() {
    val service =  MultiportService("www.youtube.come", 80)

    service.run {
        port = 8080
        query(prepareRequest() + " to port $port")
    }.also {
        println(it) //prints query function result because run return last expression or result
    }
}