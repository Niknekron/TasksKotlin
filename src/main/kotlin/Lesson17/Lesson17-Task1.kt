package org.example.Lesson17

class QuizItem(
    questionText: String,
    answerText: String,
) {
    val question: String = questionText
        get() = field

    var answer: String = answerText
        get() = field
        set(value) {
            field = value
        }
}

fun main() {
    val quiz = QuizItem(
        questionText = "What is the capital of France?",
        answerText = "Paris"

    )

    println("Question: ${quiz.question}")

    println("Answer: ${quiz.answer}")
    quiz.answer = "Paris"
    println("Updated asnwer: ${quiz.answer}")
}