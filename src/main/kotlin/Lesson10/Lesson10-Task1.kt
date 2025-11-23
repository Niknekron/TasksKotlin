package org.example.Lesson10

fun main() {
    throwOfDice()
}

fun throwOfDice() {
    println("Man throw")
    val throwingPeople = rollDice()
    println("A person dropped out: $throwingPeople")

    println("Machine throw")
    val throwingMachine = rollDice()
    println("A machine dropped out: $throwingMachine")

    if (throwingPeople < throwingMachine) {
        println("The machines won")
    } else if (throwingPeople > throwingMachine) {
        println("The humans won")
    } else {
        println("Everyone lost")
    }
}

fun rollDice(): Int = (1..6).random()
