package com.xyz.androidcleanarchitecture.compose

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import kotlinx.coroutines.delay

// Simulate a callback-based API
class MyCallbackApi {
    private var callback: ((String) -> Unit)? = null

    fun registerCallback(cb: (String) -> Unit) {
        callback = cb
    }

    fun unregisterCallback() {
        callback = null
    }

    suspend fun simulateUpdates() {
        delay(1000)
        callback?.invoke("Update 1")
        delay(3000)
        callback?.invoke("Update 2")
        delay(3000)
        callback?.invoke("Update 3")
        delay(3000)
        callback?.invoke("Update 4")

    }
}

@Composable
fun CallbackExample() {
    val api = remember { MyCallbackApi() }

    val myState by produceState<String>(initialValue = "Initial") {
        api.registerCallback { value = it }
        api.simulateUpdates()
        awaitDispose { api.unregisterCallback() }
    }

    Text(text = "State: $myState")
}


