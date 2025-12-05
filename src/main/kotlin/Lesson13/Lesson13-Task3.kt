package org.example.Lesson13

class CompanyParameters(
    val name: String,
    val numberPhone: Long,
    val companyName: String?,
) {
    fun companyPrint() {
        val companyPrint = companyName ?: "Not specified"

        println("- Name: $name")
        println("- Phone: $numberPhone")
        println("- Company; $companyPrint")
    }
}

fun main() {
    val phoneBook = listOf(
        CompanyParameters("Pavel", 1234567890, null),
        CompanyParameters("Dmitrii", 9876543210, "null"),
        CompanyParameters("Agent 007", 333444555, "Google"),
        CompanyParameters("Antony", 1000123945, null),
        CompanyParameters("Daril", 47685930, "Phillips")
    )

    println("Companies in phone book:")

    phoneBook
        .mapNotNull{ it.companyName }
        .forEach { println(it) }
}