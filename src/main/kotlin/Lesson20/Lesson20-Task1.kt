package org.example.Lesson20

fun main() {
    val newYearGreeting: (String) -> String = { username ->
        "Happy new year $username"
    }
    val message = newYearGreeting("Alex")
    println(message)
}