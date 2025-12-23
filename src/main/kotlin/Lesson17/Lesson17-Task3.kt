package org.example.Lesson17

class Folder(
    name: String,
    filesCount: Int,
    val isSecret: Boolean,
) {
    private val _name: String = name
    private val _filesCount: Int = filesCount

    val name: String
        get() {
            return if (isSecret) {
                "Hidden folder"
            } else {
                _name
            }
        }

    val filesCount: Int
        get() {
            return if (isSecret) {
                0
            } else {
                _filesCount
            }
        }
}

fun main() {
    val secretFolder = Folder(
        name = "Documents",
        filesCount = 42,
        isSecret = true,
    )

    println("Name: ${secretFolder.name}")
    println("Files: ${secretFolder.filesCount}")
}