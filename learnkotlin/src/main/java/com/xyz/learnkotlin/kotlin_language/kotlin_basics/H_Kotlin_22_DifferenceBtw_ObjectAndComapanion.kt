package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// --------------------- Refer From Gemini ----------------------
// Differences between object declarations and companion object declarations in Kotlin.
// Both are used to create singleton-like behavior, but they serve distinct purposes and have different characteristics.

// ====== Object Declaration ============
//  What it is: An object declaration defines a class and creates a single instance of that
//              class at the same time. It's a way to create a singleton in Kotlin.
//  Purpose: To create a single, globally accessible instance of a class.
//  This is useful for:
//  Utility classes: Classes with helper functions that don't need multiple instances.
//  Managers: Classes that manage resources or coordinate actions.
//  Singletons: Ensuring that only one instance of a class exists throughout the application.
//
//  Characteristics:
//      Singleton: Only one instance of the object is ever created.
//      Name: The object has a name, which is used to access its members.
//      Direct Access: You access members of an object directly using its name (e.g., MyObject.myFunction()).
//      Standalone: An object declaration is a standalone entity. It's not tied to any other class.
//      Initialization: The object is initialized when it's first accessed.
//      Inheritance: An object declaration can inherit from classes and interfaces.
//      No constructor: Object declarations do not have constructors.

object DataManager {
    private val data = mutableListOf<String>()

    fun addData(item: String) {
        data.add(item)
    }

    fun getData(): List<String> {
        return data.toList()
    }
}

fun main() {
    DataManager.addData("Item 1")
    DataManager.addData("Item 2")
    println(DataManager.getData()) // Output: [Item 1, Item 2]
}


// -------------------- Companion Object ------------------

//  What it is: A companion object is a special object declaration inside a class.
//  Purpose: To define members (functions and properties) that are logically associated with the class itself,
//  rather than with instances of the class. This is similar to static members in Java.
//
//  Characteristics:
//      Class-Level Members: Members of a companion object are accessed using the class name, not an instance of the class (e.g., MyClass.myFunction()).
//      Singleton: Like regular object declarations, a companion object is also a singleton. There's only one instance of it.
//      Name (Optional): You can give a companion object a name, but it's optional. If you don't name it, it's called Companion by default.
//      Access from Class: Members of the companion object can access private members of the enclosing class.
//      Factory Methods: companion objects are often used to implement factory methods for creating instances of the enclosing class.
//      Interfaces: Companion objects can implement interfaces.
//      Inheritance: Companion objects can inherit from classes and interfaces.
//      No constructor: Companion objects do not have constructors.

class MyClass {
    private val secret = "Shhh!"

    // Any number of Object Declaration can be done inside class
    object q{ }

    object e{ }

    // Only One Companion can be used per class
    companion object Factory {
        // Represent factory
        fun create(): MyClass {
            return MyClass()
        }
        fun printSecret(myClass: MyClass){
            println(myClass.secret)
        }
    }
}
/*fun main() {
    val instance = MyClass.create() // Using the factory method
    MyClass.printSecret(instance) // Output: Shhh!
}*/


// ------------- When to Use Which --------------
//object Declaration:
//    When you need a single instance of a class that's not tied to any other class.
//  For utility classes with helper functions.
//  For managers that coordinate actions.
//  For global singletons.
//
// companion object:
//    When you need members that are logically associated with a class, but not with instances of the class.
//  For factory methods to create instances of the class.
//  For class-level constants.
//  For helper functions that operate on the class itself.
//  When you need to access private members of the enclosing class.

//------------- In Essence ---------------
//Think of object declarations as standalone singletons.
//Think of companion objects as singletons that are "attached" to a class, providing class-level functionality.


































