package org.example.Lesson20

fun main() {

    val elements = listOf(
        "Play",
        "Settings",
        "Profile",
        "Exit"
    )

    val mappedElements: List<() -> Unit> = elements.map { element ->
        { println("Click element $element") }
    }

    mappedElements.forEachIndexed { index, action ->
        if (index % 2 == 0) {
            action()
        }
    }
}
