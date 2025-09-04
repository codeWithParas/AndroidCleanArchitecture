package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// Kotlin Open Class ? ... Search in gemini

/*
* By default every class in kotlin is Final. Members are also final.
* 1) This means you cannot inherit class unless it is marked as "open".
* 2) If you inherit class and use overriding feature then you have to make members as "open".
* 2) It essentially makes a class "open for extension".
* */

// Base class (open for inheritance)
open class Anim(val name: String) {
    open fun makeSound() {
        println("Generic animal sound")
    }
}

// Subclass inheriting from Animal
class Caw(name: String) : Anim(name) {
    override fun makeSound() {
        println("AMMMAAA");
    }
}

// Subclass inheriting from Animal
class Cat(name: String) : Anim(name) {
    override fun makeSound() {
        println("Meow!")
    }
}

fun main() {
    val dog = Caw("Buddy")
    val cat = Cat("Whiskers")

    dog.makeSound() // Output: Woof!
    cat.makeSound() // Output: Meow!
}