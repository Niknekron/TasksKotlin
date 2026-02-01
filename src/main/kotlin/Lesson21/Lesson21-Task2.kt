package org.example.Lesson21

fun List<Int>.evenNumberSum(): Int {
    return this.filter { it % 2 == 0 }.sum()
}

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7)

    val result = numbers.evenNumberSum()

    println(result)
}