package com.xyz.androidcleanarchitecture.store.presentation.products_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xyz.androidcleanarchitecture.store.presentation.products_screen.component.ProductCard
import com.xyz.androidcleanarchitecture.store.presentation.util.component.LoadingDialog
import com.xyz.androidcleanarchitecture.store.presentation.util.component.MyTopAppBar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

// In order to understand this architecture you can follow Youtube + Official Link
// Official - https://developer.android.com/codelabs/jetpack-compose-advanced-state-side-effects?authuser=1&continue=https%3A%2F%2Fdeveloper.android.com%2Fcourses%2Fpathways%2Fjetpack-compose-for-android-developers-3%3Fauthuser%3D1%23codelab-https%3A%2F%2Fdeveloper.android.com%2Fcodelabs%2Fjetpack-compose-advanced-state-side-effects#3
// Youtube - https://www.youtube.com/watch?v=TosPS55y_IY

//internal	: visible inside the same module (a set of Kotlin files compiled together)
// We will pass viewModel in this method
@Composable
internal fun ProductsScreen(
    viewModel: ProductsViewModel = hiltViewModel()
) {
    // collectAsStateWithLifecycle : Collects values from this StateFlow and represents its latest value via State in a lifecycle-aware manner.
    /*
    * To implement : collectAsStateWithLifecycle add following dependency in app/build.gradle.
    * dependencies { implementation "androidx.lifecycle:lifecycle-runtime-compose:$lifecycle_version" }
    *
    * Note: To learn more about the collectAsStateWithLifecycle() API, see the Consuming flows safely in Jetpack Compose blog post.
    * Link : https://medium.com/androiddevelopers/consuming-flows-safely-in-jetpack-compose-cde014d0d5a3
    *
    * Compose also offers APIs for Android's most popular stream-based solutions:
    * -> LiveData.observeAsState() included in the androidx.compose.runtime:runtime-livedata:$composeVersion artifact.
    * -> Observable.subscribeAsState() included in the rxjava2:$composeVersion or rxjava3:$composeVersion artifact.
    *
    * Learn Other Supported Types of States : https://developer.android.com/develop/ui/compose/state?authuser=1#use-other-types-of-state-in-jetpack-compose
    * */

    val state by viewModel.state.collectAsStateWithLifecycle()
    val scrollState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    ProductsContent(state = state, scrollState)
    JumpToBottom(scope, scrollState, state.products.size)
}

// This is testable
// We are only provide States. We will not pass any viewModel
@Composable
fun ProductsContent(
    state: ProductsViewStates,
    scrollState: LazyListState
) {

    //val listState = rememberLazyListState()
    LoadingDialog(isLoading = state.isLoading)
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { MyTopAppBar(text = "Products") }
    ) {
        LazyColumn(
            modifier = Modifier.padding(top = it.calculateTopPadding()),
            state = scrollState
        ) {
            items(state.products.size) { index ->
                ProductCard(product = state.products[index])
            }
        }
        /*LazyVerticalStaggeredGrid(
            modifier = Modifier.padding(top = it.calculateTopPadding()),
            columns = StaggeredGridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalItemSpacing = 10.dp
        ) {
            items(state.products.size) { index ->
                ProductCard(product = state.products[index])
            }
        }*/
    }

}

@Composable
fun JumpToBottom(scope: CoroutineScope, scrollState: LazyListState, size: Int) {

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Bottom
        //contentAlignment = Alignment.BottomCenter
    ) {
        Button(
            onClick = {
                scope.launch {
                    scrollState.scrollToItem(size)
                }
            }) {
            Text(text = "Jump To Bottom")
        }
        Button(
            onClick = {
                scope.launch {
                    scrollState.scrollToItem(0)
                }
            }) {
            Text(text = "Jump To Start")
        }
    }
}


















