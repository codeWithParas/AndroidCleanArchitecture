package com.xyz.learnkotlin.kotlin_language.kotlin_basics

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield

class Q_KotlinCoroutines {
}
// Learn about Coroutine in Android
// Also Refer Official : https://developer.android.com/kotlin/coroutines?authuser=1

// From YouTube
//https://www.youtube.com/watch?v=icShqRqEQgA&list=PLRKyZvuMYSIN-P6oJDEu3zGLl5UQNvx9y&index=3

// Coroutines = scope + context + dispatchers (Threads on which coroutines are executed.)
// Dispatchers :
// 1) Dispatcher.IO
// 2) Dispatcher.MAIN
// 3) Dispatcher.DEFAULT
// Coroutines made up of suspending functions.
// Important : Coroutines helps to implement functionality that can be suspended and later resumed at specific point without blocking the thread.

// Output :
/*
Start main
Other Thread DefaultDispatcher-worker-1
Start DefaultDispatcher-worker-1
End main
End DefaultDispatcher-worker-1
*/

/*
* Coroutine Building Block: A suspend function is a special type of function in
* Kotlin that can be paused and resumed. It's the fundamental building block for coroutines.
* */

suspend fun main() {
    //Check execution in app
    CoroutineScope(Dispatchers.Default).launch {
        println("Other Thread ${Thread.currentThread().name}")
        task1()
    }

    task1()
}

suspend fun task1() {
    println("Start ${Thread.currentThread().name}")
    yield()
    println("End ${Thread.currentThread().name}")
}
