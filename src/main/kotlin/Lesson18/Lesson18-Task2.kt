package org.example.Lesson18

open class Dice(
    open val sides: Int,
) {
    open fun roll() {
        val result = (1..sides).random()
        println("$sides-sided dice is result $result")
    }
}

class Dice4 : Dice(4) {
    override val sides: Int = 4
}
class Dice6 : Dice(6) {
    override val sides: Int = 6
}
class Dice8 : Dice(8) {
    override val sides: Int = 8
}

fun main() {
    val diceList: List<Dice> = listOf(
        Dice4(),
        Dice6(),
        Dice8(),
    )

    for (dice in diceList) {
        dice.roll()
    }
}