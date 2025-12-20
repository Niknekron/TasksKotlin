package org.example.Lesson16

class Order(
    val orderNumber: Int,
    status: String,
) {
    var status: String = status
        private set

    private fun changeStatus(newStatus: String) {
        status = newStatus
    }

    fun managerRequestChangeStatus(newStatus: String) {
        println("Request send to manager ...")
        changeStatus(newStatus)
        println("Order status changed to: $status")
    }

    fun main() {
        val order = Order(
            orderNumber = 101,
            status = "Created",
        )
        println("Order #${order.orderNumber}, status = ${order.status}")

        order.managerRequestChangeStatus("SHIPPED")

        println("Order #${order.orderNumber}, status = ${order.status}")
    }
}