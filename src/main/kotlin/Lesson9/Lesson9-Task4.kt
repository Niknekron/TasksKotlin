package org.example.Lesson9

fun main() {
    println("Enter five ingredients separated by commas:")
    val enterTheLists = readln()
    val newListsIngredients = enterTheLists.split(",")
    val sortedIngredients = newListsIngredients.sorted()
    println("Sorted ingredients:")
    for (item in sortedIngredients)
        println(item)
}