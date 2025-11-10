package org.example.Lesson6

fun main() {
    println("Enter your login and password")
    var enterUserLogin: String
    var enterUserPassword: String
    val login: String = "SuperAdmin"
    val password: String = "SuperPuperAdmin123!"
    do {
        println("Authorization")
        println("Enter login:")
        enterUserLogin = readln()
        println("Enter password:")
        enterUserPassword = readln()
        if (login != enterUserLogin || password != enterUserPassword) {
            println("Incorrect login or password. Try again.\n")
        }
    } while (login != enterUserLogin || password != enterUserPassword)
    println("Authorization successful!")
}