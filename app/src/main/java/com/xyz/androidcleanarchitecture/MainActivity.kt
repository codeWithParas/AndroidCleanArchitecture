package com.xyz.androidcleanarchitecture

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.loc.androidarchitecturesample.R
import com.xyz.androidcleanarchitecture.store.presentation.products_screen.ProductsScreen
import com.xyz.androidcleanarchitecture.ui.theme.AndroidCleanArchitectureTheme
import com.xyz.androidcleanarchitecture.util.Event
import com.xyz.androidcleanarchitecture.util.EventBus
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay

// https://www.youtube.com/watch?v=TosPS55y_IY
// https://github.com/lofcoding/AndroidArchitectureSample

// In order to understand this architecture you can follow Youtube + Official Codelab Link
// Official - https://developer.android.com/codelabs/jetpack-compose-advanced-state-side-effects?authuser=1&continue=https%3A%2F%2Fdeveloper.android.com%2Fcourses%2Fpathways%2Fjetpack-compose-for-android-developers-3%3Fauthuser%3D1%23codelab-https%3A%2F%2Fdeveloper.android.com%2Fcodelabs%2Fjetpack-compose-advanced-state-side-effects#3
// Youtube - https://www.youtube.com/watch?v=TosPS55y_IY

// Package -> Features => Each package will have (Presentation <-> Domain - Data) Layers

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidCleanArchitectureTheme {
                // Launch Effect
                val lifeCycle = LocalLifecycleOwner.current.lifecycle
                LaunchedEffect(key1 = lifeCycle) {
                    repeatOnLifecycle(state = Lifecycle.State.STARTED) {
                        EventBus.events.collect { events ->
                            if(events is Event.Toast){
                                Toast.makeText(this@MainActivity, events.message, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }

                //var showLandingScreen by remember { mutableStateOf(true) }
                var stateValueChange by remember { mutableStateOf("First State") }
                // Assume this launch effect is long running operation
                // Fetching Data from "ViewModel"
                LaunchedEffect(Unit) {
                    delay(5000)
                    stateValueChange = "Second State"
                }
                Scaffold(
                    topBar = { /* SearchBar() */ },
                    content = { innerPadding -> // Accept the PaddingValues parameter
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding) // Apply the padding
                        ) {
                            LandingScreen(stateValueChange, onTimeout = { str ->
                                //showLandingScreen = false
                                Toast.makeText(this@MainActivity, str, Toast.LENGTH_SHORT).show()
                            })



                            // some nested Composables
                            /*if(showLandingScreen){
                                LandingScreen(onTimeout = { str ->
                                    showLandingScreen = false
                                    Toast.makeText(this@MainActivity, str, Toast.LENGTH_SHORT).show()
                                })
                            } else {
                                ProductsScreen()
                                //CallbackExample()
                            }*/
                        }
                    }
                )
            }
        }
    }

    @Composable
    fun LandingScreen(stateUpdateValue: String, onTimeout: (str: String) -> Unit, modifier: Modifier = Modifier) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            // LaunchedEffect -> executes coroutine
            // So basically using this, we can executes long running operation from Composables.
            // There are mainly 2 problems with LaunchedEffect when we use this inside composables
            // PROBLEM 1 - IT WILL EXECUTES AGAIN DURING RECOMPOSE - which we don't want -> Solution -> LaunchedEffect(Unit) { ... }
            // PROBLEM 2 - SINCE AFTER DOING FIX FOR PROBLEM 1, IT WILL NOT RUN AGAIN DURING RECOMPOSE & SO IT WILL NOT HAVE ACCESS TO THE LATEST STATE VALUE FROM RECOMPOSITION, so i.e why after completion of LaunchEffect it will not able to give latest state value.
            // SOLUTION PROB 2 -> So to keep track of latest state value we can use rememberUpdatedState()

            val stateValue by rememberUpdatedState(stateUpdateValue)

            LaunchedEffect(Unit) {       //------Prob 1 fix-------> LaunchedEffect(Unit) { ... }

                // Problem 2 --->
                // Launch effects can have latest state values as inputs that are updated in the middle of the effect using passed input ("stateUpdateValue")  inside compose, but
                // it cannot sent back the latest updated state value after completion of the effect.
                // That means when "onTimeout(stateUpdateValue)" executes inside this effect, then it will hoist the previous value.
                // Here output is -> "First State" display in toast,
                // whereas "Text(stateUpdateValue)" will display latest value i.e, "Second State"
                // By observing the behaviour, "stateUpdate"

                delay(8000) // Simulates loading things
                //currentOnTimeout()
                //onTimeout(stateUpdateValue) //----------------->------Prob 2 ------->
                onTimeout(stateValue)     //----------------->------Prob 2 fix------->
            }
            Column {
                Text(stateUpdateValue)
                Image(painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = null)
            }
        }
    }
}






















