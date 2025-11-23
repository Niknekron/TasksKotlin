package org.example.Lesson10

fun main() {
    var humanWins = 0

    val roundResult = playRound()
    if(roundResult == "human") humanWins++

    while (true) {
        println("Want to roll the dice again? Yes/No")
        val answer = readln()

        if (answer.lowercase() != "yes") break

        val nextRound = playRound()
        if (nextRound == "human") humanWins++
    }
    println("The man won: $humanWins games")
}

fun rollDice(): Int = (1..6).random()

fun playRound(): String{
    println("Man throw")
    val throwingPeople = rollDice()
    println("A person dropped out: $throwingPeople")

    println("Machine throw")
    val throwingMachine = rollDice()
    println("A machine dropped out: $throwingMachine")

    return if (throwingPeople < throwingMachine) {
        println("The machines won")
        "machines"
    } else if (throwingPeople > throwingMachine) {
        println("The humans won")
        "human"
    } else {
        println("Everyone lost")
        "draw"
    }
}