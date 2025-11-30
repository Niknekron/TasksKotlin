package org.example.Lesson11.Task1

class UsersData (
    val id: Int,
    val login: String,
    val password: String,
    val email: String,
)

fun main () {
    val user1: UsersData = UsersData (
        id = 89123,
        login = "GigaChad",
        password = "asd910!",
        email = "abc@test.ru",
    )

    val user2: UsersData = UsersData (
        id = 90563,
        login = "SupeMan",
        password = "ghsdfoo67!?",
        email = "Qwer@test.ru"
    )

    println(user1.email)
    println(user1.id)
    println(user1.login)
    println(user1.password)

    println()

    println(user2.email)
    println(user2.id)
    println(user2.login)
    println(user2.password)
}