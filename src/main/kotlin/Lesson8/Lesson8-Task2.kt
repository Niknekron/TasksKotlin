package org.example.Lesson8

fun main() {
    val arrayIngredients: Array<String> = arrayOf("Sausage", "Cheese", "Snacks", "Egg", "Onion", "Mayounnaise")

    println("Enter the ingredient name to search")
    val enterUsersIngredient = readln()

    var found = false

    for (ingredient in arrayIngredients) {
        if (ingredient  == enterUsersIngredient) {
            println("Ingredient $enterUsersIngredient is in the recipe!")
            found = true
            break
        }
    }
    if (!found) {
        println("There is no such ingredient in the recipe")
    }
}