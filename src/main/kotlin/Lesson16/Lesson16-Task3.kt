package org.example.Lesson16

class User(
    val login: String,
    private val password: String
) {
    fun checkPassword(input: String): Boolean {
        return input == password
    }
}

fun main() {
    val user = User(
        login = "Pavel",
        password = "12345"
    )
    val enteredPassword = "12345"

    val isCorrect = user.checkPassword(enteredPassword)

    if (isCorrect) {
        println("Your password are correct")
    } else {
        println("Wrong password")
    }
}