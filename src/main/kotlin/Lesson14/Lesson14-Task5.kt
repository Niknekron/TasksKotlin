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

    fun addMessage(text: String, author: String){
        val msg = Message(
            id = nextId++,
            author = author,
            text = text,
        )
        messages.add(msg)
    }

    fun addThreadMessage(parentId: Int, text: String, author: String) {
        val parentExists = messages.any { it.id == parentId }
        if (!parentExists) {
            println("Parent message with id = $parentId not found, reply is ignored")
            return
        }

        val msg = ChildMessage(
            id = nextId++,
            author = author,
            text = text,
            parentId = parentId,
        )
        messages.add(msg)
    }

    fun printChat() {
        val grouped = messages.groupBy { msg ->
            when (msg) {
                is ChildMessage -> msg.parentId
                else -> msg.id
            }
        }

        for ((parentId, msgs) in grouped) {
            val parent = msgs.find { it !is ChildMessage } ?: continue
            printSingleMessage(parent, indentLevel = 0)

            val children = msgs.filterIsInstance<ChildMessage>()
            for (child in children) {
                printSingleMessage(child, indentLevel = 1)
            }
        }
    }

    private fun printSingleMessage(message: Message, indentLevel: Int) {
        val indent = "\t".repeat(indentLevel)
        println("${indent}[${message.id}] [${message.author}] ${message.text}")
    }
}

fun main() {
    val chat = Chat()

    chat.addMessage("Всем привет", "Alice")
    chat.addMessage("Кто пойдёт играть?", "Bob")

    chat.addThreadMessage(1, "Привет, Alice!", "Charlie")
    chat.addThreadMessage(1, "Как дела?", "Dave")
    chat.addThreadMessage(2, "Я в деле", "Eve")

    chat.printChat()
}