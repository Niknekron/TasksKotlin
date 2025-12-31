package org.example.Lesson19

class SpaceShip {
    fun takeOff() {
        //TODO: add engine warm-up, fuel, check, trajectory calculation
        println("Spaceship takes off (logic wil be implimented later")
    }

    fun land() {
        // TODO: implement landing logic
        println("Spaceship lands (logic wil be implimented later)")
    }

    fun shootAsteroids() {
        TODO("Implement asteroid shooting logic")
    }

}

fun main() {
    val ship = SpaceShip()

    ship.takeOff()
    ship.land()

    ship.shootAsteroids()
}