package com.xyz.learnkotlin.kotlin_language.kotlin_basics


// Refer - https://www.programiz.com/kotlin-programming/abstract-class
// Like Java, abstract keyword is used to declare abstract classes in Kotlin.
//  An abstract class cannot be instantiated (you cannot create objects of an abstract class).
// However, you can inherit subclasses from them.
// The members (properties and methods) of an abstract class are non-abstract
// unless you explicitly use abstract keyword to make them abstract.

// Difference between open class and abstract class and interface
// Note : Person1 cannot be used in sub class until and unless it is abstract or "open"
// 1) You can do method overriding in both class type cases "abstract" and "open"
// 2) but you cannot create object for Abstract class, only inherited in other class
// 3) but you can create object for open class.
// 4) you cannot create object for interface.
// Abstract classes in Kotlin are similar to interface with one important difference.
// It's not mandatory for properties of an abstract class to be abstract or
// provide accessor implementations. Just like java.

abstract class Person1(name: String) {

    protected val age = 18

    init {
        println("My name is $name.")
    }

    // In interface every property has to be abstract
    // This property is not abstract
    // This cannot be overridden in sub class until and unless it is abstract or "open"
    fun displaySSN(ssn: Int) {
        println("My SSN is $ssn.")
    }

    open fun display(ssn: Int) {
        println("My SSN is $ssn.")
    }

    // This can be overridden in sub class without using open keyword
    abstract fun displayJob(description: String)
}

class Teacher(name: String): Person1(name) {

    override fun display(ssn: Int) {

    }

    override fun displayJob(description: String) {
        println(description)
        println(this.age)   // Accessible here
    }
}

fun main(args: Array<String>) {
    val jack = Teacher("Jack Smith")
    //jack.age   // Not Accessible Here
    jack.displayJob("I'm a mathematics teacher.")
    jack.displaySSN(23123)
}

