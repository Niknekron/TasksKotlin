package org.example.Lesson9

fun main() {
    val listsIngredients = mutableListOf("Raspberry", "Strawberry", "Mango")
    println("The recipe contains the following basic ingredisents: ${listsIngredients.joinToString(",")}")

    println("Would you like to add another ingredient? (yes/no)")
    val usersInteredResponse = readln()

    if(!usersInteredResponse.equals("yes", ignoreCase = true)) {
        println("Okay, no changes made.")
        return
    }

    println("What ingredient would you like to add?")
    val newIngredient = readln()

    val exits = listsIngredients.any { it.equals(newIngredient, ignoreCase = true)}

    if(exits) {
        println("This ingredient is already in the recipe")
        return
    }

    listsIngredients.add(newIngredient)
        for(item in listsIngredients)
            println(item)
}
