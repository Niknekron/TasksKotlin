package org.example.Lesson8

fun main() {
    val arraylistIngredient: Array<String> = arrayOf("Sausage", "Cheese", "Snacks", "Egg", "Onion", "Mayounnaise")
    println(arraylistIngredient.joinToString(","))

    println("What ingredient would you like to replace?")
    val enterIngredient = readln()

    val indexIngredient = arraylistIngredient.indexOf(enterIngredient)

    if (indexIngredient >= 0) {
        println("Enter the new ingredient")
        val newIngredient = readln()

        arraylistIngredient[indexIngredient] = newIngredient
        println("Updates ingredients:")
        println(arraylistIngredient.contentToString())
    } else {
        println("This ingridient is not in the list")
    }
}