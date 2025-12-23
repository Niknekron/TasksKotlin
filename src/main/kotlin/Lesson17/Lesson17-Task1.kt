package org.example.Lesson17

class QuizItem(
    questionText: String,
    answerText: String,
) {
    private val _question: String = questionText
    private var _answer: String = answerText

    val question: String
        get() {
            return _question
        }

    var answer: String
        get() {
            return _answer
        }
        set(value) {
            _answer = value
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