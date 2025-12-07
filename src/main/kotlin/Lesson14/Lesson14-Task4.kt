package org.example.Lesson14

open class CelestialBody(
    val name: String,
    val hasAtmosphere: Boolean,
    val isSuitableForLanding: Boolean,
)

class Satellite(
    name: String,
    hasAtmosphere: Boolean,
    isSuitableForLanding: Boolean,
) : CelestialBody(name, hasAtmosphere, isSuitableForLanding)

class Planet(
    name: String,
    hasAtmosphere: Boolean,
    isSuitableForLanding: Boolean,
    val satellite: List<Satellite>
) : CelestialBody(name, hasAtmosphere, isSuitableForLanding) {

    fun printInfo() {
        println("Planet: $name")

        println("Satellites:")
        for (sat in satellite) {
            println("- ${sat.name}")
        }
    }
}

fun main() {
    val moon1 = Satellite(
        name = "Luna",
        hasAtmosphere = false,
        isSuitableForLanding = false
    )

    val moon2 = Satellite(
        name = "Selena",
        hasAtmosphere = false,
        isSuitableForLanding = true
    )

    val earth = Planet(
        name = "Earth",
        hasAtmosphere = true,
        isSuitableForLanding = true,
        satellite = listOf(moon1, moon2)
    )
    earth.printInfo()
}