package org.example.Lesson8

fun main() {
    val arrayNumberOfViewings: IntArray = intArrayOf(38, 52, 30, 24, 13, 5, 1)

    var total = 0

    for (view in arrayNumberOfViewings) {
        total += view
    }
println("Total views per week: $total")

    /*Alternativity^
    println(arrayNumberOfViewings.sum())*/
}