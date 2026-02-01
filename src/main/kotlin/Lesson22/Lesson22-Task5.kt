package org.example.Lesson22

data class GalacticGuide(
    val name: String,
    val decription: String,
    val dateTime: String,
    val distanceFromEarth: Double,
)

fun main() {
    val alphaCentauri = GalacticGuide(
        name = "Alpha Centauri",
        decription = "Nearest star system to the Solar System",
        dateTime = "2124-05-01 12:00",
        distanceFromEarth = 4.38,
    )

    val name = alphaCentauri.component1()
    val description = alphaCentauri.component2()
    val dateTime = alphaCentauri.component3()
    val distance = alphaCentauri.component4()

    println("Place/Event: $name")
    println("Description: $description")
    println("Date & Time: $dateTime")
    println("Distance from Earth: $distance light years")
}