package org.example.Lesson5

const val AGE_OF_MAJORITY = 18

fun main() {
    val yearthOfBirth = readln().toInt()
    val currentYear: Int = 2025
    val currentAge: Int = currentYear - yearthOfBirth
    val finalText = if (currentAge >= AGE_OF_MAJORITY) {
        println("Show special content")
    } else {
        println("Back to main screen")
    }
}