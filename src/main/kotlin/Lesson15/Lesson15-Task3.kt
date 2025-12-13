package org.example.Lesson15

abstract class ForumUser(
    val name: String
) {
    fun readForum() {
        println("$name read the forum")
    }

    fun writeMessage(text: String) {
        println("$name writes $text")
    }
}


class RegularUser (name: String) : ForumUser(name)

class AdminUser(name: String) : ForumUser(name) {
    fun deleteMessage(messageId: Int) {
        println("$name deletes message with id = $messageId")
    }
}

fun main() {
    val user = RegularUser(name = "Pavel")
    val admin = AdminUser(name = "Fedor")

    user.readForum()
    user.writeMessage("Hello everyone!")

    admin.readForum()
    admin.writeMessage("Please foolows the rules")
    admin.deleteMessage(3)
}