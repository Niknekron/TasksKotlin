package org.example.Lesson11.Task2

fun main() {
    val user2 = UsersData2(
        id = 1938,
        login = "Tovarisch",
        password = "1954Stalin",
        email = "tetoviiemail@test.ru",
    )

    user2.writeBiography()
    user2.changePassword()

    user2.printInfo()
}