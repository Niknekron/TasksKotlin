package org.example.Lesson17

class User(
    login: String,
    password: String,
) {
    var login: String = login
        set(value) {
            field = value
            println("Login successfully changed")
        }
    private val _password: String = password

    val password: String
        get() = "*".repeat(password.length)
}

fun main() {
    val user = User(
        login = "Admin",
        password = "112233Qwer"
    )

    println("Login: ${user.login}")
    println("Password: ${user.password}")

    user.login = "admin_dev"

    println("Update login: ${user.login}")
    println("Password after attempt: ${user.password}")
}