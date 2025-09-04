package com.xyz.learnkotlin.kotlin_language.kotlin_basics


// Refer : https://www.programiz.com/kotlin-programming/infix-notation
// When you use || and && operations, the compiler look up for or and and functions
// Infix, in general, refers to a way of writing expressions where the operator is placed between the operands.
// This is the most common way we write mathematical expressions in everyday life. like - a + b
// 2 Types :
// Infix Member Function : Functions defined within a class
// Infix Extension Function : Functions that extend the functionality of an existing class.

// Predefined Infix Functions : "or" & "and" function
fun main(args: Array<String>) {
    val a = true
    val b = false
    var result: Boolean

    result = a or b // a.or(b)
    println("result = $result")  // result = true

    result = a and b // a.and(b)
    println("result = $result")  // result = false

    val p = Structure()
    p createPyramid 4       // p.createPyramid(4)


    // Using Member infix function
    val num1 = MyNumber(5)
    val num2 = MyNumber(3)
    val sum = num1 plus num2 // Infix notation
    println(sum.value) // Output: 8

    // Using Extension infix function
    val res = 3 times "Hello " // Infix notation
    println(res) // Output: Hello Hello Hello
}

// Custom Design Infix Function : How to create a function with infix notation?
class Structure() {

    infix fun createPyramid(rows: Int) {
        var k = 0
        for (i in 1..rows) {
            k = 0
            for (space in 1..rows-i) {
                print("  ")
            }
            while (k != 2*i-1) {
                print("* ")
                ++k
            }
            println()
        }
    }
}

// Example 1: Member Infix Function
class MyNumber(val value: Int) {
    infix fun plus(other: MyNumber): MyNumber {
        return MyNumber(this.value + other.value)
    }
    infix fun minus(other: MyNumber): MyNumber {
        return MyNumber(this.value - other.value)
    }
}

// Example 2: Extension Infix Function
infix fun Int.times(str: String): String {
    return str.repeat(this)
}