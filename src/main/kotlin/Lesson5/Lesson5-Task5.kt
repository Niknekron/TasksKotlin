package org.example.Lesson5

import kotlin.random.Random

fun main() {
    val winNumber1 = Random.nextInt(0, 43)
    val winNumber2 = Random.nextInt(0, 43)
    val winNumber3 = Random.nextInt(0,43)
    println("Enter three numbers from 0 to 42")
    val userNumber1 = readln().toInt()
    val userNumber2 = readln().toInt()
    val userNumber3 = readln().toInt()
    val winNumbers = listOf(winNumber1, winNumber2, winNumber3)
    val userNumbers = listOf(userNumber1, userNumber2, userNumber3)
    val matched = winNumbers.intersect(userNumbers)
    val count = matched.size
    if (count == 3) {
        println("You guessed all three numbers!")
    } else if (count == 2) {
        println("You guessed two numbers and won a big prize!")
    } else if (count == 1) {
        println("You guessed one numbers and won a consolation prize")
    } else {
        println("No luck! Not a single match")
    }

    println("Hidden numbers: $winNumbers")
    println("Yours numbers: $userNumbers")
    println("Matching numbers: $matched")
}