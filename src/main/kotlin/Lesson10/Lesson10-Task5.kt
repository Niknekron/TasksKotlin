package org.example.Lesson10

const val login = "qwerty"
const val password = "123456!qwerty"
object shoppingCart {
    val productList = listOf<String>("Apple", "Tomato", "Potato", "Green")
}

fun main() {
    println("Enter the login:")
    println("Enter the password:")

    val token = authorization()
    if(token == null) {
        println("Authorization failed")
        return
    }
    val cart = getToken(token)
    if(cart == null) {
        println("Access denied, wrong token")
    } else {
        println("Your product")
        for (item in cart) println(item)
    }
}

fun authorization (): String? {
    val inputLogin = readln()
    val inputPassword = readln()
    if (inputLogin == login && inputPassword == password) {
        return "ACCESS_TOKEN_123"
    } else {
        return null
    }
}

fun getToken(token: String?): List<String>? {
    return if (token == "ACCESS_TOKEN_123") {
        shoppingCart.productList
    } else  null
}