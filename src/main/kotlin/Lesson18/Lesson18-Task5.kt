package org.example.Lesson18

class Screen {
    fun drawPoint(x: Int, y: Int): String {
        return "Point at (x = $x, y= $y)"
    }

    fun drawPoint(x: Float, y: Float): String {
        return "Poinnt at (x = $x, y = $y)"
    }

    fun drawCircle(x: Int, y: Int, radius: Int): String {
        return "Circle at (x = $x, y = $y), radius = $radius"
    }

    fun drawCircle(x: Float, y: Float, radius: Float): String {
        return "Circle at (x = $x, y = $y), radius = $radius "
    }

    fun drawSquare(x: Int, y: Int, side: Int): String {
        return "Square at (x = $x, y = $y), side = $side"
    }

    fun drawSquare(x: Float, y: Float, side: Float): String {
        return "Square at (x = $x, y = $y), side = $side"
    }
}

fun main() {
    val screen = Screen()

    println(screen.drawPoint(10, 20))
    println(screen.drawCircle(10, 20, 5))
    println(screen.drawSquare(10, 20, 8))

    println(screen.drawPoint(10.5f, 20.5f))
    println(screen.drawCircle(10.5f, 20.5f, 5.5f))
    println(screen.drawSquare(0.5f, 20.5f, 5.5f))
}