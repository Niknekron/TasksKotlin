package org.example.Lesson9

fun main() {
    val allIngredients = mutableListOf<String>()
    repeat(5) { index ->
        println("Enter ingredient №${index + 1}:")
        val item = readln().trim()
        allIngredients.add(item)
    }

    val uniqueSorted = allIngredients.toSet().sorted()

    val prepared = uniqueSorted.toMutableList()
    if (prepared.isNotEmpty()) {
        prepared[0] = prepared[0].replaceFirstChar { it.uppercase() }
    }

    println(prepared.joinToString(", "))
    }