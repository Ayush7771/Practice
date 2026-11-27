fun main() {
    println(createConfig("xyz.com", 8080, "Ayush"))
}

fun createConfig(host : String, port : Int, name : String) : String?{
    DatabaseConfig(host, port, name).run {
        return if (validate()){
            this.port = 5432
            connectionString()
        } else null
    }
}

class DatabaseConfig(
    var host : String,
    var port : Int,
    var name : String
){
    fun validate() : Boolean = host.isNotBlank() && port in 1..65535 && name.isNotBlank()

    fun connectionString(): String = "jdbc:postgresql://$host:$port/$name"
}