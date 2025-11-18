package org.example.Lesson9

fun main() {
    val listOfIngredient = listOf("Apples", "Cheese", "Snacks", "Fish", "Onion", "Meat")

    println("The recipe contains the following ingredients: ${listOfIngredient.joinToString(",")}")

    println("nlistOfIngredient")
    for (ingredient in listOfIngredient)
        println(ingredient)
}