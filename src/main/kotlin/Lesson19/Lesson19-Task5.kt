package org.example.Lesson19

enum class Gender {
    MALE,
    FEMALE,
}

class Person(
    val name: String,
    val gender: Gender,
)

fun printInstruction() {
    println("Enter person data in the following format")
    println("Name Gender")
    println("Available genders: MALE, FEMALE")
    println("Example: Petr, MALE")
    println()
}

fun readPerson(index: Int): Person {
    while (true) {
        println("Enter perspn ${index + 1}")

        val input = readln().trim()

        val parts = input.split(Regex("\\s+"))

        if (parts.size < 2) {
            println("Error: enter both name and gender. Example: Pavel MALE")
            continue
        }

        val name = parts[0]
        val genderInput = parts[1].uppercase()
        val gender = Gender.entries.find { it.name == genderInput }
        if (gender == null) {
            println("Error: unknown gender '$genderInput. Available gender: MALE, FEMALE")
            continue
        }
        return Person(name, gender)
    }

    fun main() {
        printInstruction()

        val people: List<Person> = List(5) { index ->
            readPerson(index)
        }
        println()
        println("People list:")

        for (person in people) {
            println("${person.name} - ${person.gender}")
        }
    }
}
