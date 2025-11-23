package org.example.Lesson10

const val minimumNumberOfCharacters = 4

fun main() {
    println("Enter the login:")
    val loginOfAccount = readln()

    println("Enter the password:")
    val passwordOfAccount = readln()

    if (isValidCredintials(loginOfAccount, passwordOfAccount)) {
        println("Welcome to your account")
    } else {
        println("The login or password is not long enough")
    }
}

fun isValidCredintials(loginOfAccount: String, passwordOfAccount: String): Boolean {
    return loginOfAccount.length >= minimumNumberOfCharacters && passwordOfAccount.length >= minimumNumberOfCharacters
}