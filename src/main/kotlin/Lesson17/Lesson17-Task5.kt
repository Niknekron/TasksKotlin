package org.example.Lesson17

class User(
    login: String,
    password: String,
) {
    private var _login: String = login
    private var _password: String = password

    var login: String
        get() = _login
        set(value) {
            _login = value
            println("Login successfully changed")
        }

    var password: String
        get() = "*".repeat(_password.length)
        set(value) {
            println("You cannot change password")
        }
}

fun main() {
    val user = User(
        login = "Admin",
        password = "112233Qwer"
    )

    println("Login: ${user.login}")
    println("Password: ${user.password}")

    user.password = "112233Qwerty"
    user.login = "admin_dev"

    println("Update login: ${user.login}")
    println("Password after attempt: ${user.password}")
}