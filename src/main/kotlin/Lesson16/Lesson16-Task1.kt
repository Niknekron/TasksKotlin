package org.example.Lesson16

class Dice {
    private val value: Int = (1..6).random()

    fun printInfo() {
        println("Dice rolled: $value")
    }
}

fun main() {
    val dice = Dice()
    dice.printInfo()
}