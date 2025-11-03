package org.example.Lesson5

fun main() {
    println("Enter login and password")
    val enterUserLogin = readln()
    val enterUserPassword = readln()
    val nameOfAccout: String = "Zaphod"
    val passwordOfAccount: String = "PanGalactic"
    val resultOfActions = if (enterUserLogin == nameOfAccout && enterUserPassword == passwordOfAccount) {
        println("Authorization was successful!")
    } else if (enterUserLogin == nameOfAccout || enterUserPassword == passwordOfAccount){
        println("Please re-enter your data.")
    } else  {
        println("Please register in the system")
    }
}