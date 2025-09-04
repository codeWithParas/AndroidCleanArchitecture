package com.xyz.learnkotlin.kotlin_language.kotlin_basics


// Refer : https://www.programiz.com/kotlin-programming/operator-overloading
// Examples
fun main(args: Array<String>) {

    // Output : Adding x of P1 and P2 , Adding y of P1 and P2
    val p1 = Point(3, -8)
    val p2 = Point(2, 9)

    var sum = Point()
    sum = p1 + p2

    // Using Invoke : Making a object act like a function
    val testInvoke = Point(3, -8)
    testInvoke("tyu")

    println("sum = (${sum.x}, ${sum.y})")
}

// Example: Overloading "+" Operator
class Point(val x: Int = 0, val y: Int = 10) {

    // overloading plus function
    operator fun plus(p: Point) : Point {
        return Point(x + p.x, y + p.y)
    }

    operator fun invoke(name: String) {
        println("$x, $name!")
    }
}

// Example: "--" Operator Overloading
class Point1(var x: Int = 0, var y: Int = 10) {
    operator fun dec() = Point1(--x, --y)
}