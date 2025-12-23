package org.example.Lesson17

class Ship(
    name: String,
    val averageSpeed: Int,
    val homePort: String
) {
    private var _name: String = name

    var name: String
        get() = _name
        set(value) {
            println("Warning: ship name cannot be changed (attempt: '$value')")
        }
}

fun main() {
    val ship = Ship(
        name = "Aurora",
        averageSpeed = 40,
        homePort = "Saint Petersburg"
    )
    println("Name: ${ship.name}, speed: ${ship.averageSpeed}, homePort: ${ship.homePort}")

    ship.name = "Modern Aurora"

    println("After attempt, name: ${ship.name}")
}