package org.example.Lesson21

import java.io.File

fun File.writeWordToStart(word: String) {
    val oldContent = if (exists()) readLines() else ""
    val newWord = word.lowercase()
    writeText(newWord + "\n" + oldContent)
}

fun main() {
    val file = File("words.txt")

    file.writeWordToStart("Hello")
    file.writeWordToStart("My friends")
}