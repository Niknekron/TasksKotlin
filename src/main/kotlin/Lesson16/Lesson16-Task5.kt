package org.example.Lesson16

class Player(
    val name: String,
    private var health: Int,
    var attackPower: Int,
    val maxHealth: Int,

    ) {
    fun takeDamage(damage: Int) {
        if (health <= 0) {
            println("$name is already dead. Damage ignored.")
            return
        }

        health -= damage
        println("$name takes $damage. Heralth = $health")

        if (health <= 0) {
            die()
        }
    }

    fun heal(amount: Int) {
        if (health <= 0) {
            println("$name is dead and cannot be healed.")
            return
        }

        health = (health + amount).coerceAtMost(maxHealth)
        println("$name heales $amount HP. Health = $health")
    }

    private fun die() {
        health = 0
        println("$name is dead. Health = $health")
    }
}

fun main() {
    val player = Player(
        name = "Warrior",
        health = 50,
        attackPower = 10,
        maxHealth = 100,
    )

    player.takeDamage(20)
    player.heal(10)
    player.takeDamage(30)
    player.heal(50)
    player.takeDamage(10)
}