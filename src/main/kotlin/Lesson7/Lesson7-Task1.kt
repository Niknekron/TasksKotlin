package org.example.Lesson7

fun main() {
    val letters = 'a'..'z'
    val digits = 0..9
    var password = ""
        for(i in 1..3) {
        password += digits.random()
        password += letters.random()
    }
    println("Generated password: $password")
}