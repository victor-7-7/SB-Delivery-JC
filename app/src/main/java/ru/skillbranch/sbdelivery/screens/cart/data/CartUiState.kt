package ru.skillbranch.sbdelivery.screens.cart.data

import ru.skillbranch.sbdelivery.domain.CartItem
import kotlinx.serialization.Serializable

@Serializable
sealed class CartUiState {
    data class Value(val dishes: List<CartItem>) : CartUiState()
    object  Empty : CartUiState()
    object  Loading : CartUiState()
}