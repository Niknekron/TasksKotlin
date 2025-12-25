package org.example.Lesson17

class Folder(
    name: String,
    filesCount: Int,
    val isSecret: Boolean,
) {
    val name: String = name
        get() = if (isSecret) "Hidden folder" else field

    val files: Int = filesCount
        get() = if (isSecret) 0 else field
}

fun main() {
    val secretFolder = Folder(
        name = "Documents",
        filesCount = 42,
        isSecret = true,
    )

    println("Name: ${secretFolder.name}")
    println("Files: ${secretFolder.files}")
}