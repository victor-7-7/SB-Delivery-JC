package ru.skillbranch.sbdelivery.screens.stuff

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import ru.skillbranch.sbdelivery.aop.LogClassMethods
import ru.skillbranch.sbdelivery.screens.root.logic.Eff
import ru.skillbranch.sbdelivery.screens.root.logic.IEffHandler
import ru.skillbranch.sbdelivery.screens.root.logic.Msg
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

@LogClassMethods
class StuffEffHandler @Inject constructor(
    private val notifyChanel: Channel<Eff.Notification>,
    override var localJob: Job
) : IEffHandler<StuffFeature.Eff, Msg> {

    @ExperimentalCoroutinesApi
    override suspend fun handle(effect: StuffFeature.Eff, commit: (Msg) -> Unit) {
        CoroutineScope(coroutineContext + localJob).launch {

            when (effect) {
                is StuffFeature.Eff.LoadStuff -> {
                    notifyChanel.send(Eff.Notification.Text("Stuff эффект LoadStuff обработан"))
                }
            }
        }
    }
}