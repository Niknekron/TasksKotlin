package org.example.Lesson16

class Circle(private val radius: Double) {

    private val PI = 3.14

    fun circumference(): Double {
        return 2 * PI * radius
    }

    fun area(): Double {
        return PI * radius * radius
    }
}

fun main() {
    val circle = Circle(10.0)

    val circumference = circle.circumference()
    val area = circle.area()

    println("Circumference: $circumference")
    println("Area: $area")
}