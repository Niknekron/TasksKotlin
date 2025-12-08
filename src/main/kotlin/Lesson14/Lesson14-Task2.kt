package org.example.Lesson14

open class BaseLiner(
    open val nameShip: String,
    val speed: Int = 25,
    val cargoCapacity: Int = 1000,
    val numberOfPassanger: Int = 3000,
    val abilityToChopIce: Boolean = false,
) {
    open fun printInfo() {
        println(
            "Ship: $nameShip, speed = $speed, passengers = $numberOfPassanger" +
                    " cargo = $cargoCapacity, can break ice = $abilityToChopIce"
        )
    }

    open fun loadCargo() {
        println("Standard loading method")
    }
}

class Icebreaker2(
    override val nameShip: String,
) : BaseLiner(
    nameShip = nameShip,
    speed = 15,
    numberOfPassanger = 100,
    cargoCapacity = 5000,
    abilityToChopIce = true,
) {
    override fun loadCargo() {
        println("$nameShip opens stern gates for loadings.")
    }

    override fun printInfo() {
        super.printInfo()
        println("Loading method: stern gates.")
    }
}
class CargoShip2(
    name: String
) : BaseLiner(
    nameShip = name,
    18,
    numberOfPassanger = 50,
    cargoCapacity = 20000,
    abilityToChopIce = false,
) {
    override fun loadCargo() {
        println("$nameShip activates the cargo crane.")
    }
}

class PassengerLiner(name: String) : BaseLiner(name) {
    override fun loadCargo() {
        println("$nameShip deploys horizontal gangway from the board.")
    }

    override fun printInfo() {
        super.printInfo()
        println("Loading method: horizontal gangway.")
    }
}

fun main() {
    val liner = PassengerLiner("Allure of the sea")
    val cargo = CargoShip2("Heavy Loader")
    val icebreaker = Icebreaker2("Polar Bear")

    liner.printInfo()
    liner.loadCargo()

    println()

    cargo.printInfo()
    cargo.loadCargo()

    println()

    icebreaker.printInfo()
    icebreaker.loadCargo()
}