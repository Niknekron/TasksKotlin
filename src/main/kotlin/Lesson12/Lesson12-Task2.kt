package org.example.Lesson12

class WeatherInfo(var daytimeTemperature: Int,
                  var nightTemperature: Int,
                  var presenceOfPrecipitation: Boolean,) {

    fun printInfo() {
        println("Day: $daytimeTemperature, Night: $nightTemperature, Rainy: $presenceOfPrecipitation")
    }
}

fun main() {
    val day = WeatherInfo(32,15, presenceOfPrecipitation = false)
    day.printInfo()
}