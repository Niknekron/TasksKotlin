package org.example.Lesson18

open class Dice(
    protected val sides: Int,
) {
    open fun roll() {
        val result = (1..sides).random()
        println("$sides-sided dice is result $result")
    }
}

class Dice4 : Dice(4)
class Dice6 : Dice(6)
class Dice8 : Dice(8)

fun main() {
    val diceList: List<Dice> = listOf(
        Dice(4),
        Dice(6),
        Dice(8),
    )

    for (dice in diceList) {
        dice.roll()
    }
}