package ru.skillbranch.sbdelivery.screens.stuff

import java.io.Serializable

object StuffFeature {
    fun initialState(): State = State()
    fun initialEffects(): Set<Eff> = setOf()

    const val route: String = "stuff"

    data class State(
        val uiState: StuffUiState = StuffUiState.Empty
    ) : Serializable

    sealed class Eff {
        object LoadStuff: Eff()
    }

    sealed class Msg {
        object LoadStuff: Msg()
        data class ShowExample(val stuff: String) : Msg()
    }
}

sealed class StuffUiState : Serializable {
    data class Value(val stuff: String = "") : StuffUiState()
    object Empty : StuffUiState()
    object Loading : StuffUiState()
}



