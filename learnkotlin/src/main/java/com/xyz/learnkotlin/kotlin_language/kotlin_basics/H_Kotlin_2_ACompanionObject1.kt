package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// Refer : https://www.programiz.com/kotlin-programming/companion-objects

// 1) Below prog shows , how we generally fetch data using object
/*
class Person {
    fun callMe() = println("I'm called.")
}
fun main(args: Array<String>) {
    val p1 = Person()

    // calling callMe() method using object p1
    p1.callMe()
}*/

// 2) ------------- continue -------
// However, in Kotlin, you can also call callMe() method by using the class name
// For that, you need to create a companion object
/*class Person {
    companion object Test {
        fun callMe() = println("I'm called.")
    }
}
fun main(args: Array<String>) {
    Person.callMe()
}*/

// 3) ------------- continue --------
// The name of the companion object is optional and can be omitted.
class Person3 {

    // name of the companion object is omitted
    companion object {
        fun callMe() = println("I'm called.")
    }
}

fun main(args: Array<String>) {
    Person3.callMe()
}