package org.example.Lesson20

class Player(
    val name: String,
    var currentHealth: Int,
    val maximumHealth: Int,
)

fun main() {

    val healingPotion: (Player) -> Unit = { player ->
        player.currentHealth = player.maximumHealth
        println("${player.name} used healing potion. Health = ${player.currentHealth}")
    }

    val player = Player(
        name = "Superhero",
        currentHealth = 60,
        maximumHealth = 100,
    )

    println("Before potion: health = ${player.currentHealth}")

    healingPotion(player)

    println("After potion: health = ${player.currentHealth}")
}