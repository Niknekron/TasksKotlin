package org.example.Lesson15

interface Swimmable {
    fun swim()
}

interface Flyable {
    fun fly()
}

class CrucianCarp : Swimmable {
    override fun swim() {
        println("The crucian carp is swimming in the water")
    }
}

class Seagull : Flyable {
    override fun fly() {
        println("A seagull is flying in the sky")
    }
}

class Duck : Swimmable, Flyable {
    override fun fly() {
        println("A duck flies over the lake")
    }

    override fun swim() {
        println("The duck is swimming on the water")
    }
}

fun main() {
    val fish = CrucianCarp()
    val bird = Seagull()
    val duck = Duck()

    fish.swim()
    bird.fly()
    duck.swim()
    duck.fly()
}