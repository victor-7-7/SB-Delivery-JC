package ru.skillbranch.sbdelivery.screens.home.logic

import android.util.Log
import ru.skillbranch.sbdelivery.aop.LogAspect
import ru.skillbranch.sbdelivery.aop.doMoreClean
import ru.skillbranch.sbdelivery.screens.dishes.data.DishesUiState
import ru.skillbranch.sbdelivery.screens.root.logic.Eff
import ru.skillbranch.sbdelivery.screens.root.logic.RootState
import ru.skillbranch.sbdelivery.screens.root.logic.ScreenState


fun Set<HomeFeature.Eff>.toEffs(): Set<Eff> = mapTo(HashSet(), Eff::Home)

fun HomeFeature.State.reduce(msg: HomeFeature.Msg, root: RootState): Pair<RootState, Set<Eff>> {
    Log.v(LogAspect.TAG, ">>>--------HomeFeature.State.reduce()")
    val (homeState, effs) = selfReduce(msg)
    // Блок copy(homeState = homeState) будет выполнен на экземпляре ScreenState.Home,
    // который имеет свойство homeState типа HomeFeature.State
    val pair = root.updateCurrentScreenState<ScreenState.Home> { copy(homeState = homeState) } to effs
    val rootV = "$root".doMoreClean()
    val msgV = "$msg".doMoreClean()
    val pairF = "${pair.first}".doMoreClean()
    val pairS = "${pair.second}".doMoreClean()
    Log.v(LogAspect.TAG,  "Params(reduce): [root = $rootV] [msg = $msgV] | Return Value: pairF => $pairF *** pairS => $pairS")
    Log.v(LogAspect.TAG, "<<<--------HomeFeature.State.reduce()")
    return pair
}

fun HomeFeature.State.selfReduce(msg: HomeFeature.Msg): Pair<HomeFeature.State, Set<Eff>> {
    Log.v(LogAspect.TAG, ">>>--------HomeFeature.State.selfReduce()")
    val pair = when (msg) {
        is HomeFeature.Msg.ShowRecommended -> copy(
            recommended = if (msg.dishes.isEmpty()) DishesUiState.Empty
            else DishesUiState.Value(msg.dishes)
        ) to emptySet<Eff>()

        is HomeFeature.Msg.ShowBest -> copy(
            best = if (msg.dishes.isEmpty()) DishesUiState.Empty
            else DishesUiState.Value(msg.dishes)
        ) to emptySet()

        is HomeFeature.Msg.ShowPopular -> copy(
            popular = if (msg.dishes.isEmpty()) DishesUiState.Empty
            else DishesUiState.Value(msg.dishes)
        ) to emptySet()
    }
    val pairV = "$pair".replace("ru.skillbranch.sbdelivery.screens.", "")
    Log.v(LogAspect.TAG,  "Params(selfReduce): [msg = $msg]| Return Value: $pairV")
    Log.v(LogAspect.TAG, "<<<--------HomeFeature.State.selfReduce()")
    return pair
}

