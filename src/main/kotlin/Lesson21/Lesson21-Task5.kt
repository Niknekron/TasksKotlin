package org.example.Lesson21

fun Map<String, Int>.maxCategory(): String? {
    if (isEmpty()) return null

    val maxValue = values.maxOrNull() ?: return null

    return entries.first { it.value == maxValue }.key
}

fun main() {
    val skills = mapOf(
        "Strength" to 120,
        "Agility" to 90,
        "Magic" to 120,
        "Stealth" to 70
    )
    val bestSkill = skills.maxCategory()
    println("Best skill: $bestSkill")
}