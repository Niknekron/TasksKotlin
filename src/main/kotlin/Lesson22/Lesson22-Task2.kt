package org.example.Lesson22

//Обычный класс - без переопределения toString()
class RegularBook2(
    val title: String,
    val author: String,
)

//data class - Kotlin автоматически генерирует toString()
data class DataBook2(
    val title: String,
    val author: String,
)

fun main() {
    val regularBook2 = RegularBook2(
        title = "1984",
        author = "George Orwell",
    )

    val dataBook2 = DataBook2(
        title = "Two captains",
        author = "Veneamin Kaverin"
    )
    // Для обычного класса используется стандартный toString() из Any,
    // который выводит имя класса и хеш объекта в памяти.
    println("RegularBook2 output: ${regularBook2}")
    // Для data class Kotlin автоматически генерирует toString(),
    // который выводит значения всех свойств primary constructor.
    println("DataBook2 output: ${dataBook2}")
}