package org.example.Lesson15

abstract class WeatherStationStats

class Temperature(
    val celsius: Double,
) : WeatherStationStats()

class PrecipitationAmount(
    val millimeters: Int,
) : WeatherStationStats()

class WeatherServer {

    fun send(stats: WeatherStationStats) {
        when (stats) {
            is Temperature -> {
                println("Send temperature: ${stats.celsius} °C")
            }

            is PrecipitationAmount -> {
                println("Send precipitation: ${stats.millimeters} mm")
            }

            else -> {
                println("Unknown weather data types: ${stats::class.simpleName}")
            }
        }
    }
}

fun main() {
    val server = WeatherServer()

    val temp = Temperature(22.5)
    val precipitation = PrecipitationAmount(millimeters = 12)

    server.send(temp)
    server.send(precipitation)
}