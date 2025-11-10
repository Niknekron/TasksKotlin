package org.example.Lesson6

fun main() {
    println("Enter the number of seconds for the timer:")
    val totalTimeSeconds = readln().toInt()

    println("Timer started:")
    Thread.sleep(totalTimeSeconds * 1000L)
    println("$totalTimeSeconds have passed")
}