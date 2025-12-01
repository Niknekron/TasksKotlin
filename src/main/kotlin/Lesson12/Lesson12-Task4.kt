package org.example.Lesson12

class DailyWeather1(kelvinDay: Int, kelvinNight: Int) {
    val dayTempCelsius = kelvinDay - 273
    val nightTempCelsius = kelvinNight - 273

    init {
        println("Day: $dayTempCelsius°C,Night: $nightTempCelsius°C")
    }

    fun main() {
        val today = DailyWeather1(300, 285)
    }
}