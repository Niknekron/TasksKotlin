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

fun readPerson(): Person {
    val input = readLine() ?: ""
    val parts = input.split(" ")

    val name = parts[0]
    val gender = Gender.valueOf(parts[1].uppercase())

    return Person(name, gender)
}

fun main() {
    printInstruction()

    val people = mutableListOf<Person>()

    repeat(5) {
        println("Enter person ${it + 1}")
        val person = readPerson()
        people.add(person)
    }
    println()
    println("People list:")

    for (person in people) {
        println("${person.name} - ${person.gender}")
    }
}
