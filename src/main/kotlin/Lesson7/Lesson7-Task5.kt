package org.example.Lesson7

fun main() {
    println("Please create the number of characters to create a password. Minimum 6 characters ")
    val numbersOfSymbol = readln().toInt()
    if (numbersOfSymbol < 6) {
        println("Please enter a password of 6 characters or more!")
    }
    val capitalLetters = 'A'..'Z'
    val lowercaseLetters = 'a'..'z'
    val digits = '0'..'9'

    val chars = mutableListOf<Char>()
    chars += digits.random()
    chars += capitalLetters.random()
    chars += lowercaseLetters.random()

    val allChars = capitalLetters + lowercaseLetters + digits
    for (i in 1..(numbersOfSymbol - 3)) {
        chars += allChars.random()
    }

    chars.shuffle()
    val password = chars.joinToString("")

    println("Generated password: $password. Enter the password")
}
