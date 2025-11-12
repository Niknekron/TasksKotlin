package org.example.Lesson6

fun main() {
    println("Prove that you are not a robot. Solve the example.")

    var attemptCounter: Int = 3

    do {
        val numberFirst: Int = (1..9).random()
        val numberSecond: Int = (1..9).random()
        val correctAnswer = numberFirst + numberSecond

        println("What is $numberFirst + $numberSecond. Enter your result: ")
        val userAnswer = readln().toInt()


        if (userAnswer == correctAnswer) {
            println("Welcome to the system!")
            break
        } else {
            attemptCounter--
            println("Wrong! Attempts left: $attemptCounter")
        }

    } while (attemptCounter > 0)

    if (attemptCounter == 0) {
        println("Access denied!")
    }
}