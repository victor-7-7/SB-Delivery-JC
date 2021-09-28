package ru.skillbranch.sbdelivery.screens.stuff

import java.io.Serializable

object StuffFeature {
    fun initialState(): State = State()
    fun initialEffects(): Set<Eff> = setOf()

    const val route: String = "stuff"

    data class State(
        val stuff: String = "",
        val uiState: StuffUiState = StuffUiState.Value()
    ) : Serializable

    sealed class Eff {
        object LoadStuff: Eff()
    }

    sealed class Msg {
        object LoadStuff: Msg()
    }
}

sealed class StuffUiState : Serializable {
    data class Value(val prop1: String = "") : StuffUiState()
    object Empty : StuffUiState()
    object Loading : StuffUiState()
}

