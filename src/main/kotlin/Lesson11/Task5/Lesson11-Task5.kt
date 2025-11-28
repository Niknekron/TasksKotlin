package org.example.Lesson11.Task5

class Forum () {
    val users = mutableListOf<ForumMember>()
    val messages = mutableListOf<ForumMessage>()
    var nextUserid = 1

    fun createNewUser(name: String) {
        val user = Builder().userName(name).buildUser(nextUserid++)
        users.add(user)
    }

    fun createNewMessage(authorId: Int, text: String) {
        val msg = Builder().message(text).buildMessage(authorId)
        messages.add(msg)
    }

    fun printThread() {
        for (msg in messages) {
            val user = users.find { it.userId == msg.authorId }
            println("${user?.userName}: ${msg.message}")
        }
    }

    class Builder {
        private var userNames = ""
        private var messageTexts = ""

        fun userName(name: String) = apply { userNames = name }
        fun message(text: String) = apply { messageTexts = text }

        fun buildUser(id: Int) = ForumMember(id, userNames)
        fun buildMessage(authorId: Int) = ForumMessage(authorId, messageTexts)
    }


    class ForumMember(
        val userId: Int,
        val userName: String,
    )

    class ForumMessage(
        val authorId: Int,
        val message: String,
    )
}