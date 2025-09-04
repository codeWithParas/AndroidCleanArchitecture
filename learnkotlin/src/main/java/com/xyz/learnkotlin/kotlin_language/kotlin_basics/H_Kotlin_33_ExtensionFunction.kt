package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// Refer : https://www.programiz.com/kotlin-programming/extension-functions

// Suppose, you need to extend a class with new functionalities. In most programming
// languages, you either derive a new class or use some kind of design pattern to do this.
// However, in Koltin, you can also use extension function to extend a class with new
// functionalities. Basically, an extension function is a member function of a class that
// is defined outside the class.

// Extension Function :  Works with both 3rd party library class or user defined class.
fun String.getAllWords(): List<String> {
    return this.split(" ")
}

// Example: Remove First and Last Character of String
fun String.removeFirstLastChar(): String =  this.substring(1, this.length - 1)

fun main() {
    val name = "Paras Mani Sharma"
    println(name.getAllWords())
    println(name.removeFirstLastChar())
}

// Other Example :
// w.r.t Compose framework we have a extension function : collectAsStateWithLifecycle()
// Refer :  https://developer.android.com/reference/kotlin/androidx/lifecycle/compose/package-summary?authuser=1#extension-functions
