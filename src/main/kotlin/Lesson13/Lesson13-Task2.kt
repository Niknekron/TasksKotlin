package org.example.Lesson13

class CompanyInformation(
    val nameUsers: String,
    val numberPhone: Long,
    val companyName: String?,
) {
    fun companyPrint() {
        val companyPrint = companyName ?: "Not specified"

        println("- Name: $nameUsers")
        println("- Phone: $numberPhone")
        println("- Company; $companyName")
    }
}

fun main() {
    val user = CompanyInformation(
        "Nikita",
        375257610954,
        null,
    )
    user.companyPrint()
}