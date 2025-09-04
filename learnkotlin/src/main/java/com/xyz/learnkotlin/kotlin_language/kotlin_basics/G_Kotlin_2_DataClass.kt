package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// Refer : https://www.programiz.com/kotlin-programming/data-class
// https://www.youtube.com/watch?v=L0VulZZPGbI

/*
* Note :
* 1) Important - The Data class cannot be open, abstract, inner or sealed.
* 2) The class may extend other "open" classes or implement interfaces.
* 3) If you are using Kotlin version before 1.1, the class can only implement interfaces.
* 4) When you declare a data class, the compiler automatically generates several functions
*    such as toString(), equals(), hashcode(), copy(), componentN() etc behind the scenes.
* 5) Destructuring Declarations : val u1 = User("John", 29, "Male")
*                                 val (name, age, gender) = u1
* */

/*
Key Features: Data Class
- Automatic Method Generation: The compiler automatically generates the following methods:
    equals(): For structural equality checks (comparing the content of the objects).
    hashCode(): For use in hash-based collections (like HashMap).
    toString(): For a human-readable string representation of the object.
    componentN(): For destructuring declarations (e.g., val (name, age) = person).
    copy(): For creating a new object with some properties modified.
-Multiple Properties: Can have multiple properties in the primary constructor.
-Mutability: Properties can be val (read-only) or var (mutable).
-Reference Type: data classes are reference types. This means that variables of a data class type hold references to objects in memory.
-Identity: Data classes have an identity.
-Inheritance: Data classes can inherit from classes and interfaces.
-Constructors: Data classes can have constructors.*/


data class Person(val id : Int, val name : String)
data class User(val name: String, val age: Int)

fun main(args: Array<String>) {
    val u1 = User("John", 29)

    // ----------------1) using copy() - create new object --------------------------
    val u2 = u1.copy(name = "Randy")
    println("u1: name = ${u1.name}, name = ${u1.age}")
    println("u2: name = ${u2.name}, name = ${u2.age}")

    // -------------2) using toString() ------------------------------------------
    println(u1.toString())

    // -------------3) using hashCode() ------------------------------------------
    val u3 = u1.copy()
    val u4 = u1.copy(name = "Amanda")

    println("u1 hashcode = ${u1.hashCode()}")
    println("u2 hashcode = ${u2.hashCode()}")
    println("u3 hashcode = ${u3.hashCode()}")
    println("u4 hashcode = ${u4.hashCode()}")

    // -------------4) using equals() ------------------------------------------
    if (u1 == u2) println("u1 is equal to u2.") else println("u1 is not equal to u2.")
    if (u1.equals(u3) == true) println("u1 is equal to u3.") else println("u1 is not equal to u3.")

    // --------------5) Destructuring Declarations : componentN() ---------------------------------------
    val u5 = User("John", 29)
    val (name, age) = u5
    println("name = $name")
    println("age = $age")
    // This was possible because the compiler generates componentN() functions all properties for a data class
    println(u5.component1())     // John
    println(u5.component2())     // 29
}

// We can inherit other class in data class
// But we can't inherit data class in data class (because "open" keyword is not supported with data class)
// Ex : Man cannot inherit Animal

//open data class Animall(val name: String)
open class Human(open val name: String)
data class Man(override val name: String) : Human("")

