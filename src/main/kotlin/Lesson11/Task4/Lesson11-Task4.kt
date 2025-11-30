package org.example.Lesson11.Task4

class RecipeCategorie(
    val idCategory: Int,
    val title: String,
    val mainImageCategories: String,
    var isFavorite: Boolean,
    val recipes: List<Recipe>
)

class Recipe (
    val idRecept: Int,
    var nameRecipe: String,
    var imageRecipe: String,
    var descriptionRecipe: String,
    val ingredients:List<Ingredient>,
)

class Ingredient(
    val nameIngredient: String,
    val amountOfRecipe: String,
    val uniOfMeasurement: String,
    var isFavorite: Boolean,

)