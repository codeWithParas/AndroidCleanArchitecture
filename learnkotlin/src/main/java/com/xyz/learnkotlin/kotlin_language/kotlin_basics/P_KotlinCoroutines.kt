package com.xyz.learnkotlin.kotlin_language.kotlin_basics

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class P_KotlinCoroutines {
}

// Plz Refer Basics : https://kotlinlang.org/docs/coroutines-overview.html


//https://www.youtube.com/watch?v=eUfSmd-ntUI
//https://www.youtube.com/watch?v=ClbkwHaC0Ds

// It makes writing asynchronous code in a very simple way in Android
// Used in case of API response waiting

// Previous General Solution
// Using AsyncTask -> callback doInBackGround(){}, onPostExecute(){}
// Using RetroFit -> callback onResponse(){}, onFailure(){}

// Problem - calling multiple API request synchronously into one another i.e callback inside callback(CALLBACK HELL).
// This makes code bulky. Solution is coroutines. Retrofit also support coroutines from version 2.6.2
// Coroutine is a thread.

fun main() {


}

suspend fun fetchDataFromNetwork(): Boolean {
    val result = networkAPIHit()
    //updateUI(result)
    return result;
}

fun updateUI(result: Boolean) {
    // Update UI
    CoroutineScope(Dispatchers.IO).launch {
        fetchDataFromNetwork()
    }

}

fun networkAPIHit(): Boolean {
    return true
}
