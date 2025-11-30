package org.example.Lesson12

class DailyWeather(kelvinDay: Int, kelvinNight: Int) {
    val dayTempCelsius: Int
    val nightTempCelsius: Int

    init {
        dayTempCelsius = kelvinDay - 273
        nightTempCelsius = kelvinNight - 273
    }

    fun printInfo() {
        println("Day: $dayTempCelsius°C,Night: $nightTempCelsius°C")
    }

    fun main() {
        val today = DailyWeather(300,285)
        today.printInfo()
    }
}
