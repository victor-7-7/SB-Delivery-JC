package ru.skillbranch.sbdelivery.screens.dishes.data

import ru.skillbranch.sbdelivery.domain.DishItem
import java.io.Serializable

sealed class DishesUiState : Serializable {
    object Loading : DishesUiState() {
        private fun readResolve(): Any = Loading
    }

    object Empty : DishesUiState() {
        private fun readResolve(): Any = Empty
    }

    object Error : DishesUiState() {
        private fun readResolve(): Any = Error
    }

    data class Value(val dishes: List<DishItem>) : DishesUiState()
}