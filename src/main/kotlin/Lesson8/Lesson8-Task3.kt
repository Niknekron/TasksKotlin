package org.example.Lesson8

fun main() {
    fun main() {
        val arrayIngredients: Array<String> = arrayOf("Sausage", "Cheese", "Snacks", "Egg", "Onion", "Mayounnaise")

        println("Enter the ingredient name to search")
        val enterUsersIngredient = readln()

        val index = arrayIngredients.indexOf(enterUsersIngredient)

        if (index > 0) {
            println("Ingredient $enterUsersIngredient found at position $index")
        } else {
            println("There is no such ingredient in the recipe")
        }

    }
}