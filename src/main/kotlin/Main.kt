@DslMarker
annotation class CarDsl

@DslMarker
annotation class Good

@CarDsl
class Engine{
    var power = 100
    var fuel = "Petrol"
}

@CarDsl
class Car{
    var brand = "Mahindra"
    var model = "Bolero"
    var engine = Engine()

    fun engine(action : Engine.()-> Unit) : Engine{
        return engine.apply(action)
    }
}

fun buildCar(action : Car.()-> Unit) : Car{
    return Car().apply{action()}
}

fun main() {
    val car = buildCar {
        brand = "BMW"
        engine {
            this@buildCar.brand = "Ay"
        }
    }
    println(car.brand)
    println(car.model)


    println(car.engine.power)
    println(car.engine.fuel)
}