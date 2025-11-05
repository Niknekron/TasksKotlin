package org.example.Lesson5

fun main() {
    println("Enter trip distance in (km): ")
    val travelDistance = readln().toDouble()

    println("Enter fuel consumption per 100 km (litres):")
    val fuelOnOneHundredKilometers = readln().toDouble()

    println("Enter fuel price per litre:")
    val oneLiterFuel = readln().toDouble()

    val totalFuel = (travelDistance * fuelOnOneHundredKilometers) / 100.0
    val totalCostFuel = totalFuel * oneLiterFuel
    println("You'll need %.2f liters fuel".format(totalFuel))
    println("Total trip cost: %.2f currency units".format(totalCostFuel))
}