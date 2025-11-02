package org.example.Lesson5

fun main() {
    println("Enter two numbers between 0 and 42")
    val userNumber1 = readln().toInt()
    val userNumber2 = readln().toInt()
    val winNumber1: Int = 7
    val winNumber2: Int = 19
    val result = if (userNumber1 == winNumber1 && userNumber2 == winNumber2) {
        println("Congratulations! You are won the grand prize!")
    } else if (userNumber2 == winNumber2 && userNumber1 == winNumber1) {
        println("Congratulations! You are won the grand prize!")
    } else if (userNumber1 == winNumber1 || userNumber2 == winNumber2) {
        println("You are won a consolation prize!")
    } else {
        println("Failure")
    }
}