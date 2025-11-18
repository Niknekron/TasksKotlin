package org.example.Lesson9

fun main() {
    val allIngredients = mutableListOf<String>()
    repeat(5) { index ->
        println("Enter ingredient №${index + 1}")
        val nameOfIngredident = readln().trim()
        allIngredients.add(nameOfIngredident)
        val uniqueSorted = allIngredients
            .toSet()
            .toList()
            .sorted()
        val correctedLists = uniqueSorted.toMutableList()
        if (correctedLists.isNotEmpty()) {
            val first = correctedLists[0]
            if (first.isNotEmpty()) {
                val chars = first.toCharArray()
                chars[0] = chars[0].uppercaseChar()
                correctedLists[0] = String(chars)
            }
            println(correctedLists.joinToString(", "))
        }
    }
}