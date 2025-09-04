package com.xyz.learnkotlin.kotlin_language.kotlin_basics

fun main() {

    // Difference between "==" & "==="
    // "==" : checks if structural content is same
    // "===" : checks if memory address is same
    val b1 = Boy("Alice", 30)
    val b2 = Boy("Alice", 30)
    val b3 = b1
    val b4 = Boy("Mohan", 31)

    println(b1 == b2) // Output: true
    println(b1 === b2) // Output: false
    println(b1 == b3) // Output: true
    println(b1 === b3) // Output: true

}


data class Boy(val name: String, val age: Int)