package org.example.Lesson18

class Orders(
    val numberOfOrders: Int,
    val items: Any,
) {
    fun printinfo() {
        when (items) {
            is String -> {
                println("Order is: №$numberOfOrders")
                println("Item is: $items")
            }

            is List<*> -> {
                println("Order is: №$numberOfOrders")
                println("The following items have been ordered:")
                items.forEach {
                    println("- $it")
                }
            }

            else -> {
                println("Incorrect product format")
            }
        }
    }
}

fun main() {

    val order1 = Orders(
        numberOfOrders = 101,
        items = "Laptop"
    )

    val order2 = Orders(
        numberOfOrders = 102,
        items = listOf("Telephone", "Headphines", "Case")
    )

    order1.printinfo()
    println()
    order2.printinfo()
}