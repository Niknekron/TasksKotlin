package org.example.Lesson7

fun main() {
    println("Enter an even number")
    val numberOfUsers = readln().toInt()

    if (numberOfUsers % 2 == 0) {
        println("Even numbers up to $numberOfUsers")
        for (i in 0..numberOfUsers step 2) {
            println(i)
        }
    } else {
        println("The number $numberOfUsers is odd. Please enter an even number next time.")
    }
}
