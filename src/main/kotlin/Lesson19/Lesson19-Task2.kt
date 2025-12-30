package org.example.Lesson19

enum class ProductCategories {
    CLOTHES,
    STATIONERY,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            CLOTHES -> "Clothes"
            STATIONERY -> "Stationery"
            OTHER -> "Other"
        }
    }
}

class Product(
    val id: Int,
    val name: String,
    val category: ProductCategories,
) {
    fun printInfo() {
        println(
            "Product ID: $id," +
                    "Name: $name, " +
                    "Category: ${category.getDisplayName()}"
        )
    }
}

fun main() {

    val product1 = Product(
        id = 1,
        name = "T-Shirt",
        category = ProductCategories.CLOTHES,
    )

    val product2 = Product(
        id = 2,
        name = "Notebook",
        category = ProductCategories.STATIONERY
    )

    val product3 = Product(
        id = 3,
        name = "Gift Box",
        category = ProductCategories.OTHER
    )

    product1.printInfo()
    product2.printInfo()
    product3.printInfo()
}