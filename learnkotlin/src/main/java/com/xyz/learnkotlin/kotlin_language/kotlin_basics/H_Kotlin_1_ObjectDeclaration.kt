package com.xyz.learnkotlin.kotlin_language.kotlin_basics

/*
* Refer : https://www.programiz.com/kotlin-programming/object-singleton
*
* Kotlin provides an easy way to create singletons using the object declaration feature
* An object declaration can contain properties, methods and so on
* Imp *** However, they are not allowed to have constructors (which makes sense). Why?
* Similar to objects of a normal class, you can call methods and access properties by using the . notation.
* */

class TestT {
    object Abc {
        private var a: Int = 0
        var b: Int = 1

        fun makeMe12(): Int {
            a = 12
            return a
        }
    }
}



fun main(args: Array<String>) {
    val result: Int

    result = TestT.Abc.makeMe12()

    println("b = ${TestT.Abc.b}")    // b = 1
    println("result = $result")     // result = 12
}