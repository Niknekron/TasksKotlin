package org.example.Lesson9

fun main() {
    val listOfIngredient1 = listOf("eggs", "milk", "butter")
    val ingredientsPerPortions = listOf(2, 50, 15)
    println("Enter number of servings:")
    val numberOfPortions = readln().toInt()

    println("For $numberOfPortions servings you will need: ")
    for (i in ingredientsPerPortions.indices) {
        val total = ingredientsPerPortions[i] * numberOfPortions
        print("${listOfIngredient1[i]} - $total")
        if (i != ingredientsPerPortions.lastIndex) print(",")
    }
}