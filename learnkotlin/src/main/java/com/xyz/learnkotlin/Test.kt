package com.xyz.learnkotlin


fun main() {
    val rows = 5 // You can change the number of rows here

    // Upper half of the trianglefor (i in 1..rows) {
    // Print spaces
    /*for (j in 1..rows - i) {
        print("  ") // Two spaces for alignment
    }

    // Print stars
    for (k in 1..2 * i - 1) {
        print("* ")
    }*/
    println() // Move to the next line

    // Lower half of the triangle (optional)
    for (i in rows - 1 downTo 1) {
        // Print spaces
        for (j in 1..rows - i) {
            print("  ") // Two spaces for alignment
        }

        // Print stars
        for (k in 1..2 * i - 1) {
            print("* ")
        }
        println() // Move to the next line
    }
}

