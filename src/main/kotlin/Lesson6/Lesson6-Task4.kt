package org.example.Lesson6

fun main() {
    println("Guess a number from 1 to 9. You have 5 tries.")
    var numberOfAttemts: Int = 5
    val theHiddenNumber: Int = (1..9).random()
    while (numberOfAttemts > 0) {
        println("Enter your number:")
        val enteredNumber = readln().toInt()

        if (enteredNumber == theHiddenNumber) {
            println("You guessed it right")
            break
        } else {
            numberOfAttemts--
            println("You guessed wrong. Remaining attempts: $numberOfAttemts")
        }
    }
    if (numberOfAttemts == 0) {
        println("The number was guessed - $theHiddenNumber")
    }
}
