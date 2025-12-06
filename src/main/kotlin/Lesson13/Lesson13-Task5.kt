package org.example.Lesson13

class ContactInfoSafe(
    val name: String,
    val numberPhone: Long?,
    val companyName: String?,
) {
    fun printContact() {
        val companyPrint = companyName ?: "Not specified"
        val phonePrint = numberPhone?.toString() ?: "Invalid number"

        println("- Name: $name")
        println("- Phone: $numberPhone")
        println("- Company; $companyPrint")
    }
}

fun main() {
    println("Enter name:")
    val nameInput = readln()

    println("Enter number:")
    val numberInput = readln()

    println("Enter company name (optional):")
    val companyInput = readln()
    val company = if (companyInput.isBlank()) null else companyInput

    val phoneLong: Long? = try {
        numberInput.toLong()
    } catch (e: NumberFormatException) {
        println("Error: ${e::class.qualifiedName}")
        null
    }

    val contact = ContactInfoSafe(
        name = nameInput,
        numberPhone = phoneLong,
        companyName = company,
    )

    println("Contact Info:")
    contact.printContact()
}