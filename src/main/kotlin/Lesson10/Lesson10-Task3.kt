package org.example.Lesson10

fun main() {
    println("See how many characters the password will have:")
    val lengthPassword = readln().toInt()

    val generatedPassword = createdPassword(lengthPassword)
    println("Generated password: $generatedPassword")
}

fun createdPassword(length: Int): String {
    val digits = "0123456789"
    val specials = "!\"#$%&'()*+,-./ "

    var result = ""

    for (i in 0 until length ) {
        val nextChar = if (i % 2 == 0) {
            val index = (digits.indices).random()
            digits[index]
        } else {
            val index = (specials.indices).random()
            specials[index]
        }
        result += nextChar
    }
    return  result
}