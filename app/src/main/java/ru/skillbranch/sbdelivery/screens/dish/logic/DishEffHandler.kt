package ru.skillbranch.sbdelivery.screens.dish.logic

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import ru.skillbranch.sbdelivery.aop.LogClassMethods
import ru.skillbranch.sbdelivery.screens.root.logic.Msg
import ru.skillbranch.sbdelivery.repository.DishRepository
import ru.skillbranch.sbdelivery.screens.root.logic.Eff
import ru.skillbranch.sbdelivery.screens.root.logic.IEffHandler
import javax.inject.Inject
import kotlin.coroutines.coroutineContext

@LogClassMethods
class DishEffHandler @Inject constructor(
    private val dishRepo: DishRepository,
    private val notifyChanel: Channel<Eff.Notification>,
    override var localJob: Job
) : IEffHandler<DishFeature.Eff, Msg> {

    private val errHandler = CoroutineExceptionHandler{_, t ->
        t.printStackTrace()
        t.message?.let { notifyChanel.trySend(Eff.Notification.Error(it)) }
    }

    override suspend fun handle(effect: DishFeature.Eff, commit: (Msg) -> Unit) {

        CoroutineScope(coroutineContext + localJob + errHandler).launch {
            when (effect) {
                is DishFeature.Eff.LoadDish -> {
                    dishRepo.findDish(effect.dishId)
                        .map(DishFeature.Msg::ShowDish)
                        .map(Msg::Dish)
                        .collect { commit(it) }
                }

                is DishFeature.Eff.AddToCart -> {
                    dishRepo.addToCart(effect.id, effect.count)
                    dishRepo.cartCount()
                        .let(Msg::UpdateCartCount)
                        .also(commit)
                    notifyChanel.send(Eff.Notification.Text("В корзину добавлено ${effect.count} товаров"))
                }

                is DishFeature.Eff.LoadReviews -> {
                    dishRepo.loadReviews(effect.dishId)
                        // todo: А если список отзывов пустой???
                        .let(DishFeature.Msg::ShowReviews)
                        .let(Msg::Dish)
                        .also(commit)
                }

                is DishFeature.Eff.SendReview -> {
                    val review = dishRepo.sendReview(effect.id, effect.rating, effect.review)
                    // todo: А разве уже отправленный на сервер отзыв не будет загружен с сервера???
                    dishRepo.loadReviews(effect.id).plus(review)
                        .let(DishFeature.Msg::ShowReviews)
                        .let(Msg::Dish)
                        .also(commit)
                    notifyChanel.send(Eff.Notification.Text("Отзыв успешно отправлен"))
                }
            }
        }
    }
}



