package com.xyz.androidcleanarchitecture.store.presentation.products_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xyz.androidcleanarchitecture.store.domain.repository.ProductsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductsViewModel @Inject constructor(
    val productsRepository: ProductsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProductsViewStates())
    val state = _state.asStateFlow()            // Achieve Encapsulation by making Immutable State Variable : This we will use
    /*Define a second immutable variable suggestedDestinations of type StateFlow. This is the public read-only variable
    that can be consumed from the UI. Exposing a read-only variable while using the mutable variable internally
    is a good practice. By doing this, you ensure the UI state cannot be modified unless it is through the ViewModel,
    which makes it the single source of truth. The extension function asStateFlow converts the flow from mutable to immutable.*/

    init {
        getProducts()
    }

    fun getProducts(){
        viewModelScope.launch {
            //_state.value = _state.value.copy(isLoading = true)
            _state.update {
                it.copy(isLoading = true)
            }
            productsRepository.getProducts()
                .onRight { products ->
                    _state.update {
                        it.copy(isLoading = false, products = products)
                    }

                }.onLeft { error ->
                    _state.update {
                        it.copy(isLoading = false, error = error.error.message)
                    }
                }

        }
    }

    class MyCallbackApi {
        private var callback: ((String) -> Unit)? = null

        fun registerCallback(cb: (String) -> Unit) {
            callback = cb
        }

        fun unregisterCallback() {
            callback = null
        }

        suspend fun longOperationUpdates() {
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
}