package org.example.Lesson11.Task2

class usersData2 (
    val id: Int,
    val login: String,
    var password: String,
    val email: String,
    var biography: String? = null,
) {
    fun printInfo() {
        println("ID: $id")
        println("Login: $login")
        println("Password: $password")
        println("Email: $email")
        println("Bio ${biography ?: "empty"}")
    }

    fun writeBiography() {
        println("Enter your bio:")
        val textBio = readln()
        biography = textBio
    }

    fun changePassword() {
        println("Enter the current password:")
        val currentPasswords = readln()

        if (currentPasswords != password) {
            println("Wrong password")
            return
        }
        println("Enter new password:")
        val newPassword = readln()
        password = newPassword
        println("password change")
    }
}