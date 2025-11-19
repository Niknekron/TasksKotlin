package org.example.Lesson9

fun main() {
    println("Enter five ingredients separated by commas:")
    val userInput = readln().split(", ").sorted()
    println("Sorted ingredients:")
    for (item in userInput)
        println(item)
}