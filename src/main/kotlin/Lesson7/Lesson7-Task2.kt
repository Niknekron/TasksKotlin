package org.example.Lesson7

fun main() {
    var codeFromSms = (1000..9999).random()
    println("Your authorization code is $codeFromSms")
    var enteredCode: Int
    do {
        println("Enter the code:")
        enteredCode = readln().toInt()
        if (enteredCode == codeFromSms) {
            println("The code was entered correctly. Welcome to the system!")
            break
        } else {
            println("Incorrect code. Sendind a new code.")
            codeFromSms = (1000..9999).random()
            println("You new code is - $codeFromSms ")
        }
        } while(true)
    }
