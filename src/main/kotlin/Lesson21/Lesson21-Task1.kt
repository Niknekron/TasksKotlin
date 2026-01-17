package org.example.Lesson21

fun String.vowelsCount(): Int {
    val vowels = setOf(
        'a', 'e', 'i', 'o', 'u',
        'A', 'E', 'I', 'O', 'U'
    )

    var count = 0
    for (char in this) {
        if (char in vowels) {
            count++
        }
    }
    return count
}

fun main() {
    val text = "Hello"

    println(text.vowelsCount())
}

