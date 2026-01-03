package org.example.Lesson20

fun main() {

    val elements = listOf(
        "Play",
        "Settings",
        "Profile",
        "Exit"
    )

    val mappedElements = elements.map { element ->
        "Click element $element"
    }

    mappedElements.forEachIndexed { index, value ->
        if (index % 2 == 0) {
            println(value)
        }
    }
}
