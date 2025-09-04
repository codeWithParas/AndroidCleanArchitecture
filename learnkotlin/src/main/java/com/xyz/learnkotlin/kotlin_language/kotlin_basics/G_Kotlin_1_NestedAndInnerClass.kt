package com.xyz.learnkotlin.kotlin_language.kotlin_basics


// Similar like Java, Kotlin allows you to define a class within another class known as nested class

// The nested class
// The nested class in Kotlin is similar to static nested class in Java.
class Outer {

    val a = "Outside Nested class."

    // This class is acting like a static member of Outer class
    // So can be called on the name of Outer class. Without creating Outer object.
    class Nested {
        val b = "Inside Nested class."
        fun callMe() = "Function call from inside Nested class."
    }
}

// Kotlin Inner Class

class Outer1 {
    val foo = "Calling Inner Class from Outside Reference."

    //Use "inner" keyword : Can be accessed only by Outer1 object
    inner class Nested1 {
        // Error! cannot access member of outer class.
        fun callMe() = foo
    }
}

fun main(args: Array<String>) {
    // accessing member of Nested class
    println(Outer.Nested().b)

    // creating object of Nested class
    // Not require object of Outer Class to access.
    val nested = Outer.Nested()
    println(nested.callMe())

    // Test Inner Class - require object of Outer Class to access.
    val outer = Outer1()
    println(outer.foo)
    println(outer.Nested1().callMe())
}

