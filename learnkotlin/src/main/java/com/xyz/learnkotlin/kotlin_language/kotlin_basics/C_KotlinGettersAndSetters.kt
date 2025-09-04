package com.xyz.learnkotlin.kotlin_language.kotlin_basics

class C_KotlinGettersAndSetters {
}

/*
* https://www.programiz.com/kotlin-programming/getters-setters
* */

fun main(args: Array<String>) {

    val p = NewTest()
    p.name = "jack"
    println("${p.name}")
}


//The following code in Kotlin
class Test {
    var name: String = "defaultValue"
}
//is equivalent to
class NewTest {
    var name: String = "defaultValue"
        // setter
        set(value) {
            field = value
        }
        // getter
        get() = field
}

