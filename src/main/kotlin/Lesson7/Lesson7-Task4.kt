package org.example.Lesson7

fun main() {
    println("Enter the number of seconds for the timer")
    val numberOfSecond = readln().toInt()
    for (i in numberOfSecond downTo 0) {
        println(i)
        Thread.sleep(1000)
        if (i == 0)
            println("Time's up!")
    }
}