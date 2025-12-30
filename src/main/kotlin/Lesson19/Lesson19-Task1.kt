package org.example.Lesson19

enum class FishType {
    GUPPY,
    ANGELFISH,
    GOLDFISH,
    SIAMESEF_FIGHTING_FISH,
}

fun main() {
    println("You can add the following fish to your aquarium:")

    for (fish in FishType.values()) {
        println("-$fish")
    }

}