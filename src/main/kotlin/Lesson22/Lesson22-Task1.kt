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

    println("RegularBook comparison: ${regularBook1 == regularBook2}")

    val dataBook1 = DataBook(
        "1984",
        "George Orwell"
    )

    val dataBook2 = DataBook(
        "1984",
        "George Orwell"
    )

    println("DataBook comparison: ${dataBook1 == dataBook2}")
}