package org.example.Lesson5

fun main() {
    val userText = readln().toInt()
    val a: Int = 10
    val b: Int = 14
    val exampleSolution = a+b
    val resultExample = if (exampleSolution == userText) {
        println("Welcome")
    } else {
        println("Access denied")
    }
}