package ru.skillbranch.sbdelivery.screens.cart.data

import kotlinx.serialization.Serializable

@Serializable
sealed class ConfirmDialogState {
    data class Show(val id: String, val title:String) : ConfirmDialogState()
    object Hide : ConfirmDialogState()
}