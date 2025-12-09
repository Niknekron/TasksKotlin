package org.example.Lesson14

open class Message(
    val id: Int,
    val author: String,
    val text: String,
)

class ChildMessage(
    id: Int,
    author: String,
    text: String,
    val parentId: Int,
) : Message(id, author, text)

class Chat {
    private val messages = mutableListOf<Message>()
    private var nextId = 1

    fun addMessage(text: String, author: String): Int {
        val msg = Message(
            id = nextId++,
            author = author,
            text = text,
        )
        messages.add(msg)
        return msg.id
    }

    fun addThreadMessage(parentId: Int, text: String, author: String): Int {
        val parentExists = messages.any { it.id == parentId }
        if (!parentExists) {
            println("Parent message with id = $parentId not found, reply is ignored")
            return -1
        }

        val msg = ChildMessage(
            id = nextId++,
            author = author,
            text = text,
            parentId = parentId,
        )
        messages.add(msg)
        return msg.id
    }

    fun printChat() {
        val grouped = messages.groupBy { msg ->
            when (msg) {
                is ChildMessage -> msg.parentId
                else -> msg.id
            }
        }

        for ((parentId,msgs) in grouped) {
            val parent = msgs.find { it !is ChildMessage } ?: continue

            printSingleMessage(parent, identLevel = 1)
        }
    }

    private fun printSingleMessage(message: Message, identLevel: Int) {
        val indent = "\t".repeat(identLevel)
        println("${indent}[${message.id}] [${message.author}] ${message.text}")
    }
}

fun main() {
    val chat = Chat()

    val id1 = chat.addMessage("Всем привет", "Alice")
    val id2 = chat.addMessage("Кто пойдёт играть?", "Bob")

    chat.addThreadMessage(id1, "Привет, Alice!", "Charlie")
    chat.addThreadMessage(id1, "Как дела?", "Dave")
    chat.addThreadMessage(id2, "Я в деле", "Eve")

    chat.printChat()
}