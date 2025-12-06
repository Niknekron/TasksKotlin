package org.example.Lesson13

class ContactInformation(
    val name: String,
    val numberPhone: Long,
    val companyName: String?,
) {
    fun printContact() {
        val companyPrint = companyName ?: "Not specified"
        println("- Name: $name")
        println("- Phone: $numberPhone")
        println("- Company; $companyPrint")
    }
}

fun main() {
    val phoneBook = mutableListOf<ContactInformation>()

    while (true) {
        println("Enter name or stop for finish:")
        val name = readln()
        if (name.lowercase() == "stop")
            break
        println("Enter the phone number:")
        val phoneInput = readln()
        val phone = phoneInput.toLongOrNull()

        if (phone == null) {
            println(" Phone number is incorrect — contact NOT added.")
            continue
        }

        println("Enter company (optional):")
        val companyInput = readln()
        val company = if (companyInput.isBlank()) null else companyInput

        val contact = ContactInformation(name, phone, company)
        phoneBook.add(contact)

        println("Contact add!")
    }

    println("Phone Book:")
    phoneBook.forEach { it.printContact() }
}