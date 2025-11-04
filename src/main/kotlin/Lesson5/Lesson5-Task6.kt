package org.example.Lesson5

const val MIN_BMI_INDEX = 0.0

fun main() {
    println("Enter your weight in kilograms and height in meters separated by a period.")
    val weightInKilograms = readln().toDouble()
    val heightInCentimeters = readln().toDouble()
    val heightInMeters = heightInCentimeters / 100.0
    val bmiIndex = weightInKilograms / (heightInMeters * heightInMeters)
    when (bmiIndex) {
        in MIN_BMI_INDEX..18.5 -> println("%.2f Underweight".format(bmiIndex))
        in 18.5 .. 25.0 -> println("%.2f Normal body weight".format(bmiIndex))
        in 25.0 .. 30.0 -> println("%.2f Overweight".format(bmiIndex))
        else -> println("%.2f Obesity".format(bmiIndex))

    }
}