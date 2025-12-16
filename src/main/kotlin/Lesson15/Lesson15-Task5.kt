package org.example.Lesson15

interface Movable {
    fun move()
}

interface PassengerTransport {
    val maxPassengers: Int
    var currentPassengers: Int

    fun loadPassengers(count: Int) {
        currentPassengers = (currentPassengers + count).coerceAtMost(maxPassengers)
        println("Passengers loaded, current = $currentPassengers / $maxPassengers")
    }

    fun unloadPassengers(count: Int) {
        currentPassengers = (currentPassengers - count).coerceAtLeast(0)
        println("Passengers unloaded, current = $currentPassengers / $maxPassengers")
    }
}

interface CargoTransport {
    val maxCargoTons: Int
    var currentCargoTons: Int

    fun loadCargo(tons: Int) {
        currentCargoTons = (currentCargoTons + tons).coerceAtLeast(maxCargoTons)
        println("Cargo, loaded, current = $currentCargoTons / $maxCargoTons tons")
    }

    fun unloadCargo(tons: Int) {
        currentCargoTons = (currentCargoTons - tons).coerceAtLeast(0)
        println("Cargo, unloaded, current = $currentCargoTons / $maxCargoTons tons")
    }
}

class Car : Movable, PassengerTransport {
    override val maxPassengers: Int = 3
    override var currentPassengers: Int = 0

    override fun move() {
        println("Car moves")
    }

    override fun loadPassengers(count: Int) {
        val newValue = currentPassengers + count
        if (newValue > maxPassengers) {
            println("Car: cannot load $count passengers (max=$maxPassengers, current = $currentPassengers)")
            return
        }
        currentPassengers = newValue
        println("Car: loaded $count passengers (current = $currentPassengers)")
    }
}

class Truck : Movable, PassengerTransport, CargoTransport {
    override val maxPassengers: Int = 1
    override var currentPassengers: Int = 0

    override val maxCargoTons: Int = 2
    override var currentCargoTons: Int = 0

    override fun move() {
        println("Truck moves")
    }
}

fun main() {
    val car1 = Car()
    val car2 = Car()
    val truck = Truck()

    car1.loadPassengers(3)
    car2.loadPassengers(2)
    truck.loadPassengers(1)
    truck.loadPassengers(2)
    truck.loadCargo(2)

    car1.move()
    car2.move()
    truck.move()

    car1.unloadPassengers(3)
    car2.unloadPassengers(2)
    truck.unloadPassengers(1)
    truck.unloadCargo(2)
}