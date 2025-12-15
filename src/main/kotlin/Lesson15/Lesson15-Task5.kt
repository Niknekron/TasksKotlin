package org.example.Lesson15

interface Movable {
    fun move()
}

interface PassengerTransport {
    val maxPassengers: Int
    val currentPassengers: Int

    fun loadPassengers(count: Int)
    fun unloadPassengers(count: Int)
}

interface CargoTransport {
    val maxCargoTons: Int
    val currentCargoTons: Int

    fun loadCargo(tons: Int)
    fun unloadCargo(tons: Int)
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

    override fun unloadPassengers(count: Int) {
        val newValue = currentPassengers - count
        if (newValue < 0) {
            println("Car: cannot unload $count passengers (current = $currentPassengers)")
            return
        }
        currentPassengers = newValue
        println("Car: unloaded $count passengers (current = $currentPassengers)")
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

    override fun loadPassengers(count: Int) {
        val newValue = currentPassengers + count
        if (newValue > maxPassengers) {
            println("Truck: cannot load $count passengers (max=$maxPassengers, current = $currentPassengers)")
            return
        }
        currentPassengers = newValue
        println("Truck: loaded $count passenger(s) (current=$currentPassengers)")
    }

    override fun unloadPassengers(count: Int) {
        val newValue = currentPassengers - count
        if (newValue < 0) {
            println("Truck: unloaded $count passenger(s)(current=$currentPassengers)")
            return
        }
        currentPassengers = newValue
        println("Truck: unloaded $count passenger(s) (current=$currentPassengers)")
    }

    override fun loadCargo(tons: Int) {
        val newValue = currentCargoTons + tons
        if (newValue > maxCargoTons) {
            println("Truck cannot load $tons tons (max=$maxCargoTons, current = $currentCargoTons)  ")
            return
        }
        currentCargoTons = newValue
        println("Truck: loaded $tons tons (current =$currentCargoTons)")
    }

    override fun unloadCargo(tons: Int) {
        val newValue = currentCargoTons - tons
        if (newValue < 0) {
            println("Truck: cannot unload $tons (current=$currentCargoTons)  ")
            return
        }
        currentCargoTons = newValue
        println("Truck: unloaded $tons tons (current=$currentCargoTons)")
    }
}

fun main() {
    val car1 = Car()
    val car2 = Car()
    val truck = Truck()

    car1.loadPassengers(3)
    car2.loadPassengers(3)

    truck.loadPassengers(2)

    car1.move()
    car2.move()
    truck.move()

    car1.unloadPassengers(3)
    car2.unloadPassengers(3)

    truck.unloadPassengers(2)

}