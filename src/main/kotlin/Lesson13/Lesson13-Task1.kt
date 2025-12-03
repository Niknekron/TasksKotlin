package org.example.Lesson13

class UsersData(name: String, phone: Long, company: String?) {
    val nameUsers: String
    val numberPhone: Long
    val companyName: String?

    init {
        nameUsers = name
        numberPhone = phone
        companyName = company
    }
}