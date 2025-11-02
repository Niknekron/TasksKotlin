package org.example.Lesson4

fun main() {
    val day = 5
    val isEven = day % 2 == 0
    val isArmsDay = !isEven
    val isAbdominalDay = !isEven
    val isLegsDay = isEven
    val isBackDay = isEven

    println(
        "Hand exercises: $isArmsDay\n" +
                "Leg exercises: $isLegsDay\n" +
                "Back exercises: $isBackDay\n" +
                "Abdominal exercises: $isAbdominalDay"
    )
}