package org.example.Lesson14

const val COLOR_BLACK = "black"
const val COLOR_WHITE = "white"
abstract class Figure(
    val color: String,
) {
    abstract fun area(): Double
    abstract fun perimetr(): Double
}

class Circle(
    color: String,
    val radius: Double,
) : Figure(color) {
    override fun area(): Double {
        return Math.PI * radius * radius
    }

    override fun perimetr(): Double {
        return 2 * Math.PI * radius
    }
}

class Rectangle(
    color: String,
    val width: Double,
    val height: Double
) : Figure(color) {
    override fun area(): Double {
        return width * height
    }

    override fun perimetr(): Double {
        return 2 * (width + height)
    }
}

fun main() {
    val figures = listOf(
        Circle(COLOR_BLACK, 5.0),
        Circle(COLOR_WHITE, 3.0),
        Rectangle(COLOR_BLACK, 4.0, 6.0),
        Rectangle(COLOR_WHITE, 10.0, 2.0)
    )
    val sumPerimeterBlack = figures
        .filter { it.color == COLOR_BLACK }
        .sumOf { it.perimetr() }
    val sumAreaWhite = figures
        .filter { it.color == COLOR_WHITE }
        .sumOf { it.area() }
    println("Sum of perimeters of black figures: $sumPerimeterBlack")
    println("Sum of areas of white figures: $sumAreaWhite")
}
