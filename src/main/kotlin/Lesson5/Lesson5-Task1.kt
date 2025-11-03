package org.example.Lesson5

fun main() {
    val userText = readln().toInt()
    val firstNumber: Int = 10
    val secondNumber: Int = 14
    val exampleSolution = firstNumber + secondNumber
    val resultExample = if (exampleSolution == userText) {
        println("Welcome")
    } else {
        println("Access denied")
    }
}