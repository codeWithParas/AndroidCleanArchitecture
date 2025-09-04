package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// By default every property(variables and methods) are abstract in interface
// Important : A function with body cannot be abstract
interface MyInterface {

    val test: Int   // abstract property

    fun foo() : String      // abstract method (returns String) : compulsory to override
    fun test()              // abstract method : compulsory to override
    /*abstract*/ fun hello() {
        // method with default implementation abstract not applied here
        // body (optional)
        // Not compulsory to override in inherited class
    }
}

// There is no abstract or open keyword in interface. Everything will be overridden by default
class InterfaceImp : MyInterface {

    override val test: Int = 25

    // compulsory to override
    override fun foo() = "Lol"

    // compulsory to override
    override fun test() {
    }

    // Not compulsory to override
    override fun hello() {

    }
}

/*
* Interfaces A and B both declare functions foo() and bar(). Both of them implement foo(),
* but only B implements bar() (bar() is not marked as abstract in A, because this is the default for interfaces
* if the function has no body). Now, if you derive a concrete class C from A, you have to override bar() and
* provide an implementation.
* However, if you derive D from A and B, you need to implement all the methods that you have inherited from
* multiple interfaces, and you need to specify how exactly D should implement them. This rule applies both to
* methods for which you've inherited a single implementation (bar()) and to those for which you've inherited
* multiple implementations (foo()).
* */

interface A {
    fun foo() {
        println("A Foo")
    }

    //abstract fun bar()
    fun bar()       // If no body is provided then by Default this func treated as abstract.
    // And needs to be implemented whichever class implements his interface
}

interface B {
    fun foo() {
        println("B Foo")
    }

    fun bar() {
        println("B Bar")
    }
}

class C : A {
    override fun bar() {
        println("C Bar")
    }
}

class D : A, B {
    override fun foo() {
        super<A>.foo()
        super<B>.foo()
    }

    override fun bar() {
        super.bar()
    }

}

fun main() {
    val d = D()
    d.foo()
    d.bar()
}