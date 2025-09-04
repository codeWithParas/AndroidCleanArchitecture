package com.xyz.learnkotlin.kotlin_language.kotlin_basics

// Refer : https://www.programiz.com/kotlin-programming/sealed-class
// https://www.youtube.com/watch?v=Gk2Z5zthdkw


// ------------------- Example 1 -----------------------------
/*
* Before going into details about sealed classes, let's explore what problem they solve
* In the above program, the base class Expr has two derived classes Const (represents a number)
* and Sum (represents sum of two expressions). Here, it's mandatory to use else branch for default
* condition in when expression.
* Compulsory to add else branch in when expression
* (Fix this using sealed class)
*
* --------------- Few Important Notes ----------
* 1) All subclasses of a sealed class must be declared in the same file where sealed class is declared.
* 2) A sealed class is abstract by itself, and you cannot instantiate objects from it.
* 3) You cannot create non-private constructors of a sealed class; their constructors are private by default.
* */

open class Expr
class Const(val value: Int) : Expr()
class Sum(val left: Expr, val right: Expr) : Expr()

fun eval(e: Expr): Int =
    // Compulsory to add else branch in when expression
    when (e) {
        is Const -> e.value
        is Sum -> eval(e.right) + eval(e.left)
        else -> throw IllegalArgumentException("Unknown expression")
    }


// Solution by Sealed Class
sealed class Expr1 {
    class Const1(val value: Double) : Expr1()
    class Sum1(val left: Expr1, val right: Expr1) : Expr1()
    object NotANumber : Expr1()
}

fun eval(e: Expr1): Double =
    when (e) {
        is Expr1.Const1 -> e.value
        is Expr1.Sum1 -> eval(e.right) + eval(e.left)
        Expr1.NotANumber -> java.lang.Double.NaN
    }




// ------------------- Example 2 ------------------------------

// Sealed Class : It is used to define a limited set of values.
// Used specially in the case when data received from API response.

sealed class Data {
    data class Success(val data: String) : Data()
    data class Failed(val error: String) : Data()
    object Loading : Data()
}

fun getAPIData(): Data {
    //return Data.Failed((100..200).random().toString())
    //return Data.Loading
    return Data.Success((100..200).random().toString())
}

fun main() {
    val data = getAPIData()
    when (data) {
        is Data.Success -> {
            println(data)
        }
        is Data.Failed -> {
            println(data)
        }
        is Data.Loading -> {
            println(data)
        }
    }
}