package org.example.Lesson21

fun List<Int>.evenNumberSum(): Int {
    var sum = 0

    for (number in this) {
        if (number % 2 == 0) {
            sum += number
        }
    }
    return sum
}

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7)

    val result = numbers.evenNumberSum()

    println(result)
}