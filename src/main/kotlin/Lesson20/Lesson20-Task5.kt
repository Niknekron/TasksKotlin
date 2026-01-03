package org.example.Lesson20

import kotlin.invoke

class Robot {
    private val phrases = listOf(
        "Hi, i'm human",
        "System OK",
        "I'm ready to go",
        "Smile :)",
        "The weather is good today",
    )

    private var modifier: ((String) -> String)? = null
    fun setModifier(mod: (String) -> String) {
        modifier = mod
    }

    fun say() {
        val phrase = phrases.random()
        val result = modifier?.invoke(phrase) ?: phrase

        println(result)
    }
}

fun main() {
    val robot = Robot()
    robot.say()

    val reverseModifier: (String) -> String = { text ->
        text.reversed()
    }
    robot.setModifier(reverseModifier)

    robot.say()
}

