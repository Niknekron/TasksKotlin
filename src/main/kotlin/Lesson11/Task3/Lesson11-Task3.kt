package org.example.Lesson11.Task3

class UsersData (
    val name: String,
    val avatar: String, //Подразумевается что здесь будет ссылка на URL аватара
    var status: String,
)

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

fun main() {
    val p1 = UsersData("Alex", "avatar1.png", "микрофон выключен")
    val p2 = UsersData("Maria", "avatar2.png", "разговаривает")
    val room = Rooms(
        cover = "cover1.png",
        title = "Комната про Kotlin"
    )
    room.addParticipant(p1)
    room.addParticipant(p2)
    room.statusUpdate("Alex", "разговаривает")

}