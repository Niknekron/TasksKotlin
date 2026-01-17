package org.example.Lesson20

class Player(
    val name: String,
    val hasKey: Boolean,
)

fun main() {
    val checkDoor: (Player) -> String = { player ->
        if (player.hasKey) {
            "Player opened the door"
        } else {
            "The door is closed"
        }
    }

    val playerWithKey = Player(
        name = "Hero",
        hasKey = true,
    )

    val playerWithoutKey = Player(
        name = "Thief",
        hasKey = false,
    )

    println(checkDoor(playerWithKey))
    println(checkDoor(playerWithoutKey))
}