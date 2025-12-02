package org.example.Lesson12

class DailyWeather1(
    var kelvinDay: Int,
    var kelvinNight: Int,
    val hasPrecipitation: Boolean
) {
    val dayTempCelsius = kelvinDay - 273
    val nightTempCelsius = kelvinNight - 273

    init {
        println("Day: $dayTempCelsius°C, Night: $nightTempCelsius°C, Rain: $hasPrecipitation")
    }

    fun main() {

        val weatherList = mutableListOf<DailyWeather1>()

        for(i in 1..30) {
            val randomKelvinDay = (260..303). random()
            val randomKelvinNight = (253..288).random()
            val randomPrecipitation = listOf(true, false).random()

            val day = DailyWeather1(
                kelvinDay = randomKelvinDay,
                kelvinNight = randomKelvinNight,
                hasPrecipitation = randomPrecipitation
            )

            val dayTemps = weatherList.map { it.dayTempCelsius }
            val nightTemps = weatherList.map { it.nightTempCelsius }

            val avgDay = dayTemps.average()
            val avgNight = nightTemps.average()

            val rainyDays = weatherList.count { it.hasPrecipitation}

            println("Average day temp = $avgDay")
            println("Average night temp = $avgNight")
            println("Days with precipitation = $rainyDays")
        }
    }
}
