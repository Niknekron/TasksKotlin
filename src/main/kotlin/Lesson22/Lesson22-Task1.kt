package org.example.Lesson22

class RegularBook(
    val title: String,
    val author: String,
)

data class DataBook(
    val title: String,
    val author: String,
)

fun main() {
    val regularBook1 = RegularBook(
        "1984",
        "George Orwell"
    )

    val regularBook2 = RegularBook(
        "1984",
        "George Orwell"
    )
// RegularBook — обычный класс.
//Оператор == сравнивает ссылки на объекты.
// Даже при одинаковых значениях свойств объекты считаются разными.
    println("RegularBook comparison: ${regularBook1 == regularBook2}")

    val dataBook1 = DataBook(
        "1984",
        "George Orwell"
    )

    val dataBook2 = DataBook(
        "1984",
        "George Orwell"
    )
// DataBook — data class.
// Для data-class Kotlin автоматически создает equals(), который сравнивает значения свойств.
// Поэтому объекты с одинаковыми данными считаются равными.
    println("DataBook comparison: ${dataBook1 == dataBook2}")
}