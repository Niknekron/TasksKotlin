package org.example.Lesson22

class SimpleBook(
    val title: String,
    val author: String,
)

data class InfoBook(
    val title: String,
    val author: String,
)

fun main() {
    val simpleBook = SimpleBook(
        title = "Brave New World",
        author = "Aldous Huxley",
    )
    // Для обычного класса используется toString() из Any,
    // поэтому выводится имя класса и hash-код объекта

    val infoBook = InfoBook(
        title = "Brave New World",
        author = "Aldous Huxley",
    )
    // Для data class Kotlin автоматически генерирует toString(),
    // который выводит имя класса и значения всех свойств

    println(simpleBook)
    println(infoBook)
}