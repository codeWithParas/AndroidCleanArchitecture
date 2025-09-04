package com.xyz.learnkotlin.kotlin_language.kotlin_basics

//Visibility Modifiers Inside Package - https://www.programiz.com/kotlin-programming/visibility-modifiers

/*
*  4 Types of Modifiers :
*
*  1) public	: declarations are visible everywhere
*  2) internal	: visible inside the same module (a set of Kotlin files compiled together)
*  3) private	: visible inside the file containing the declaration
*  4) protected	: not available for packages (used only for subclasses - for overriding)
* */

// Let's take an example:
open class Base() {
    var a = 1                 // public by default - visible to package
    internal val d = 4        // visible inside the same module

    private var b = 2         // private to Class
    protected open val c = 3  // visible to the Base and the Derived class
    protected fun e() { }     // visible to the Base and the Derived class
}

class Derived: Base() {

    // a, c, d, and e() of the Base class are visible
    // b is not visible

    override val c = 9        // c is protected

    // Function e overrides if declared as open
    /*override fun e() {
        super.e()
    }*/
}

fun main(args: Array<String>) {
    val base = Base()

    // base.a and base.d are visible
    // base.b, base.c and base.e() are not visible

    val derived = Derived()
    // derived.c is not visible
}
