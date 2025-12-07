package org.example.Lesson14.Task1

open class CruiseLiner(
    open val nameShip: String,
    val speed: Int = 25,
    val cargoCapacity: Int = 1000,
    val numberOfPassanger: Int = 3000,
    val abilityToChopIce: Boolean = false,
) {
    fun printInfo() {
        println(
            "Ship: $nameShip, speed = $speed, passengers = $numberOfPassanger" +
                    " cargo = $cargoCapacity, can break ice = $abilityToChopIce"
        )
    }
}

class Icebreaker(
    override val nameShip: String
) : CruiseLiner(
    nameShip = nameShip,
    speed = 15,
    numberOfPassanger = 100,
    cargoCapacity = 5000,
    abilityToChopIce = true,
)

class CargoShip(
   override val nameShip: String
) : CruiseLiner(
    nameShip = nameShip,
    speed = 18,
    numberOfPassanger = 50,
    cargoCapacity = 20000,
    abilityToChopIce = false,
)

fun main() {
    val liner = CruiseLiner("Allure of the sea")
    val cargo = CargoShip("Heavy Loader")
    val icebreaker = Icebreaker("Polar Bear")

    liner.printInfo()
    cargo.printInfo()
    icebreaker.printInfo()
}