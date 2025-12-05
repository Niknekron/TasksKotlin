package org.example.Lesson13

class OneUser (
    val name: String,
    val numberPhone: Long,
    val companyName: String?,
) {
    fun companyPrint() {
        val companyPrint = companyName ?: "Not specified"

        println("- Name: $name")
        println("- Phone: $numberPhone")
        println("- Company: $companyPrint")
    }
}

fun main() {
    val user = OneUser(
        "Nikita",
        375257610954,
        null,
    )
    user.companyPrint()
}