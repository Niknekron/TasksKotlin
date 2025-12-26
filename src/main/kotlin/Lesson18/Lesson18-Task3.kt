package org.example.Lesson18

open class Animal(
    val name: String,
) {
    open fun eat() {
        println("$name eat")
    }

    fun sleep() {
        println("$name sleep")
    }
}

class Fox(name: String) : Animal(name) {
    override fun eat() {
        println("$name eats berries")
    }
}

class Dog(name: String) : Animal(name) {
    override fun eat() {
        println("$name eats bones")
    }
}

class Cat(name: String) : Animal(name) {
    override fun eat() {
        println("$name eats fish")
    }
}

fun main() {
    val animals: List<Animal> = listOf(
        Fox("Fox"),
        Dog("Dog"),
        Cat("Cat"),
    )

    for (animal in animals) {
        animal.eat()
    }
}