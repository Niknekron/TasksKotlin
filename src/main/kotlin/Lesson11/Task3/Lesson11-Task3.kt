package org.example.Lesson11.Task3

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