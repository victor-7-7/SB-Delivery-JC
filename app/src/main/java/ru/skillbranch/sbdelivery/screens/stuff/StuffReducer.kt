package ru.skillbranch.sbdelivery.screens.stuff

import android.util.Log
import ru.skillbranch.sbdelivery.aop.LogAspect
import ru.skillbranch.sbdelivery.screens.root.logic.Eff
import ru.skillbranch.sbdelivery.screens.root.logic.RootState
import ru.skillbranch.sbdelivery.screens.root.logic.ScreenState

fun Set<StuffFeature.Eff>.toEffs(): Set<Eff> = mapTo(HashSet(), Eff::Stuff)

fun StuffFeature.State.selfReduce(msg: StuffFeature.Msg): Pair<StuffFeature.State, Set<Eff>> {
    val pair = when (msg) {
        is StuffFeature.Msg.LoadStuff -> this to setOf(StuffFeature.Eff.LoadStuff).toEffs()
        is StuffFeature.Msg.ShowExample -> copy(uiState = StuffUiState.Value(stuff = msg.stuff)) to emptySet()
        else -> this to emptySet()
    }
    return pair
}

fun StuffFeature.State.reduce(msg: StuffFeature.Msg, root: RootState): Pair<RootState, Set<Eff>> {
    Log.v(LogAspect.tag, ">>>--------StuffFeature.State.reduce()")
    val (stuffState, effs) = selfReduce(msg)
    // Блок copy(stuffState = stuffState) будет выполнен на экземпляре ScreenState.Stuff,
    // который имеет свойство stuffState типа StuffFeature.State
    val pair = root.updateCurrentScreenState<ScreenState.Stuff> { copy(stuffState = stuffState)} to effs
    Log.v(LogAspect.tag, "<<<--------StuffFeature.State.reduce()")
    return pair
}

