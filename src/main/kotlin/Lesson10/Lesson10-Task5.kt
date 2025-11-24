package org.example.Lesson10

const val LOGIN = "qwerty"
const val PASSWORD = "123456!qwerty"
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
    if (inputLogin == LOGIN && inputPassword == PASSWORD) {
        return generateToken()
    } else {
        return null
    }
}

fun generateToken(length: Int = 32): String {
    val characterSet = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"
    var getToken = ""

    repeat(length) {
        getToken += characterSet.random()
    }

    return getToken
}

fun getToken(token: String?): List<String>? {
    return if (token == "ACCESS_TOKEN_123") {
        shoppingCart.productList
    } else  null
}