package org.example.Lesson12

class TemperaturesData {
    var daytimeTemperature: Int = 34
    var nightTemperature: Int = 14
    var presenceOfPrecipitation: Boolean = true
    fun printInfo() {
        println("Day: $daytimeTemperature, Night: $nightTemperature, Rainy: $presenceOfPrecipitation")
    }
}

fun main() {
    val day1 = TemperaturesData()
    day1.daytimeTemperature = 35
    day1.nightTemperature = 14
    day1.presenceOfPrecipitation = false

    val day2 = TemperaturesData()
    day2.daytimeTemperature = 31
    day2.nightTemperature = 10
    day2.presenceOfPrecipitation = true

    day1.printInfo()
    day2.printInfo()
}

