package org.example.Lesson6

fun main() {
    println("Enter the number of seconds for the timer:")
    var totalTimeSeconds = readln().toInt()
    var remainingTime = totalTimeSeconds
    while (remainingTime > 0) {
        println("Timer started:")
        Thread.sleep(1000L)
        remainingTime--
        println("Seconds left ${remainingTime}")
    }
    println("Time is up!")
}