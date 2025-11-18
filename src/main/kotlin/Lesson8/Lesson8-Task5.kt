package org.example.Lesson8

fun main() {
    println("Enter the planned quantity of ingredients (in numbers):")
    val quantityOfIngridient = readln().toInt()
    val arrayAllIngredients = Array(quantityOfIngridient) { "" }

    for (i in 0 until quantityOfIngridient) {
        println("Enter the name of one ingredient #${i + 1}:")
        val nameOfIngredient = readln()
        arrayAllIngredients[i] = nameOfIngredient
    }
    println(arrayAllIngredients.joinToString(","))
}