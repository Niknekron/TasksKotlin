package org.example.Lesson11.Task4

class RecipeCategories(
    val idCategory: Int,
    val title: String,
    val mainImageCategories: String,
    var isFavorite: Boolean,

)

class Recipe (
    val idRecept: Int,
    var nameRecipe: String,
    var imageRecipe: String,
    var descriptionRecipe: String,
    val ingredients:List<Ingredients>,
    var numberOfServings: Int,
    val title: String,
    var isFavorite: Boolean,
    val idCategory: Int,
)

class Ingredients (
    val nameIngredient: String,
    val amountOfRecipe: String,
    val uniOfMeasurement: String,
    var isFavorite: Boolean,

)