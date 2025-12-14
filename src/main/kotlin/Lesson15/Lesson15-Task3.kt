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

    abstract fun showActions()
}

class RegularUser(name: String) : ForumUser(name) {
    override fun showActions() {
        println("$name can: read forum, write messages")
    }
}

class AdminUser(name: String) : ForumUser(name) {
    fun deleteMessage(messageId: Int) {
        println("$name deletes message with id = $messageId")
    }

    fun deleteUser(userName: String) {
        println("$name deletes user: $userName")
    }

    override fun showActions() {
        println("$name can: read forum, write messages, delete messages, delete users")
    }
}

fun main() {
    val user = RegularUser(name = "Pavel")
    val admin = AdminUser(name = "Fedor")

    user.showActions()
    user.readForum()
    user.writeMessage("Hello everyone!")

    admin.showActions()
    admin.readForum()
    admin.writeMessage("Please foolows the rules")
    admin.deleteMessage(3)
    admin.deleteUser("Pavel")
}