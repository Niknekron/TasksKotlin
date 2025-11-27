package org.example.Lesson11.Task3

import javax.naming.Name

class Rooms (
    val cover: String,
    val title: String,
    val participants: MutableList<UsersData> = mutableListOf()
)
{
    fun addParticipant(participant: UsersData) {
        participants.add(participant)
    }

    fun statusUpdate (userName: String, newStatus: String) {
        val user = participants.find { it.name == userName }
        if (user != null) {
            user.status = newStatus
        }
    }
}