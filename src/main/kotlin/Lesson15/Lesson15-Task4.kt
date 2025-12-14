package org.example.Lesson15

open class Product(
    val name: String,
    val stock: Int,
)

interface AcessorySearchable {
    fun searchAcessory()
}

class Accessory(
    name: String,
    stock: Int,
) : Product(name, stock)

class Instrument(
    name: String,
    stock: Int,
) : Product(name, stock), AcessorySearchable {
    override fun searchAcessory() {
        println("Searching accessories for instrument: $name ...")
        println("Search completed.")
    }
}

fun main() {
    val guitar = Instrument(name = "Guitar", stock = 5)
    val strings = Accessory(name = "Guitar strings", stock = 50)

    println("Instrument: ${guitar.name}, stock =${guitar.stock}")
    println("Acessory: ${strings.name}, stock =${strings.stock}")

    guitar.searchAcessory()
}