package org.example.Lesson22

data class User(
    val id: Int,
    val name: String,
    val email: String
)

fun main() {
    val user = User(
        id = 1,
        name = "Clint",
        email = "ClintEastwood@gmail.com"
    )

    val (id, name, email) = user

    println("Id:${id}")
    println("Name: ${name}")
    println("Email: ${email}")
}