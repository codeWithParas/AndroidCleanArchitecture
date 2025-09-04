package com.xyz.learnkotlin.kotlin_language.kotlin_basics

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.math.BigInteger

// https://kotlinlang.org/docs/flow.html#representing-multiple-values

// What is Kotlin Flow ?
// It is a part of Coroutine Concepts in which we study asynchronous data flow.
// On the basis of previous understanding - it represent combination of 2 concepts - Sequence and Suspend (Asynchronous)
// i.e Asynchronous stream of values
// To represent the stream of values that are being computed asynchronously, we can use a Flow<Int> type
// just like we would use a Sequence<Int> type for synchronously computed values

// Also Refer For More About Flow :
// https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/-flow/

fun simple(): Flow<Int> = flow { // flow builder
    for (i in 1..3) {
        delay(2000) // pretend we are doing something useful here
        emit(i) // emit next value
    }
}

fun main() = runBlocking<Unit> {
    // Launch a concurrent coroutine to check if the main thread is blocked
    launch {
        for (k in 1..6) {
            println("I'm not blocked $k")
            delay(3000)
        }
    }
    // Collect the flow
    simple().collect { value -> println(value) }

    println(" fibonacci ------- ")
    fibonacci().take(50).collect { println(it) }
}


fun fibonacci(): Flow<BigInteger> = flow {
    var x = BigInteger. ZERO
    var y = BigInteger. ONE
    while (true) {
        emit(x)
        x = y. also {      // update x = y
            y += x          // update y = y+x
        }
    }
}






// --------------------------- PREVIOUS DISCUSSION ------------------------

// Kotlin Flows is used to represent multiple values ?

// A suspending function asynchronously returns a single value, but how can we return multiple
// asynchronously computed values? This is where Kotlin Flows come in.
// Kotlin flows are cold streams of asynchronously computed values.

// 1)  Multiple values can be represented - Using List
// Multiple values can be represented in Kotlin using collections. For example, we can have a simple
// function that returns a List of three numbers and then print them all using forEach:

/*fun simple(): List<Int> = listOf(1, 2, 3)
fun main() {
    simple().forEach { value -> println(value) }
}*/


// 2)  Multiple values can be represented - Using Sequences
// If we are computing the numbers with some CPU-consuming blocking code (each computation taking 100ms),
// then we can represent the numbers using a Sequence

/*fun simple(): Sequence<Int> = sequence { // sequence builder
    for (i in 1..3) {
        Thread.sleep(100) // pretend we are computing it
        yield(i) // yield next value
    }
}
fun main() {
    simple().forEach { value -> println(value) }
}*/


// 3) Multiple values can be represented - Using Suspend
// However, this computation blocks the main thread that is running the code. When these values are computed
// by asynchronous code we can mark the simple function with a suspend modifier, so that it can perform its work
// without blocking and return the result as a list:

/*suspend fun simple(): List<Int> {
    delay(1000) // pretend we are doing something asynchronous here
    return listOf(1, 2, 3)
}

fun main() = runBlocking<Unit> {  // Runs a new coroutine and blocks the current thread interruptibly until its completion
    simple().forEach { value -> println(value) }
}*/


// ------ 4) ----------------
// What is Kotlin Flow ?
// On the basis of previous understanding - it represent combination of 2 concepts - Sequence and Suspend (Asynchronous)
// i.e Asynchronous stream of values
// To represent the stream of values that are being computed asynchronously, we can use a Flow<Int> type
// just like we would use a Sequence<Int> type for synchronously computed values

/*
fun simple(): Flow<Int> = flow { // flow builder
    for (i in 1..3) {
        delay(100) // pretend we are doing something useful here
        emit(i) // emit next value
    }
}

fun main() = runBlocking<Unit> {
    // Launch a concurrent coroutine to check if the main thread is blocked
    launch {
        for (k in 1..3) {
            println("I'm not blocked $k")
            delay(100)
        }
    }
    // Collect the flow
    simple().collect { value -> println(value) }
}*/
