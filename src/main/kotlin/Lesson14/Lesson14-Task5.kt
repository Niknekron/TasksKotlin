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

class Chat() {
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

    fun addThreadMessages(parentId: Int, text: String, author: String): Int {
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
        val parents = messages.filter { it !is ChildMessage }

        for (parent in parents) {
            printSingleMessage(parent, identLevel = 0)


            val children = messages.filter { msg ->
                msg is ChildMessage && msg.parentId == parent.id
            }

            children.forEach { child ->
                printSingleMessage(child, identLevel = 1)
            }
        }
    }

    private fun printSingleMessage(message: Message, identLevel: Int) {
        val indent = "\t".repeat(identLevel)
        println("${indent}[${message.id}] [${message.author}] ${message.text}")
    }

    fun main() {
        val chat = Chat()

        val id1 = chat.addMessage("Всем привет", "Alice")
        val id2 = chat.addMessage("Кто пойдёт играть?", "Bob")

        chat.addThreadMessages(id1, "Привет, Alice!", "Charlie")
        chat.addThreadMessages(id1, "Как дела?", "Dave")
        chat.addThreadMessages(id2, "Я в деле", "Eve")

        chat.printChat()
    }
}