package org.example.Lesson12

class DailyWeather(kelvinDay: Int, kelvinNight: Int) {
    val dayTempCelsius = kelvinDay - 273
    val nightTempCelsius = kelvinNight - 273

    fun printInfo() {
        println("Day: $dayTempCelsius°C,Night: $nightTempCelsius°C")
    }

    fun main() {
        val today = DailyWeather(300, 285)
        today.printInfo()
    }
}
