package org.example.Lesson11.Task5

class Forum () {
    val users = mutableListOf<ForumMember>()
    val messages = mutableListOf<ForumMessage>()
    var nextUserid = 1

    fun createNewUser (name: String): ForumMember {
        val user = ForumMember(nextUserid++, name)
        users.add(user)
        return user
    }

    fun createNewMessage(authorId: Int, text: String): ForumMessage {
        val message = ForumMessage(authorId, text)
        messages.add(message)
        return message
    }

    fun printThread() {
        for (msg in messages) {
            val user = users.find { it.userId == msg.authorId }
            println("${user?.userName}: ${msg.message}")
        }
    }
}

class ForumMember(
    val userId: Int,
    val userName: String,
)

class ForumMessage(
    val authorId: Int,
    val message: String,
)