package ru.skillbranch.sbdelivery.screens.dish.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.skillbranch.sbdelivery.R
import ru.skillbranch.sbdelivery.data.network.res.ReviewRes
import ru.skillbranch.sbdelivery.screens.dish.data.ReviewUiState
import ru.skillbranch.sbdelivery.screens.dish.logic.DishFeature
import ru.skillbranch.sbdelivery.screens.root.ui.AppTheme
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.round
import androidx.core.graphics.toColorInt

@Composable
fun DishReviews(reviews: ReviewUiState, rating: Float, accept: (DishFeature.Msg) -> Unit) {
    when (reviews) {
        is ReviewUiState.Loading -> Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.secondary)
        }

        is ReviewUiState.Value -> Reviews(
            reviews = reviews.reviewList,
            rating = rating,
            onAddReview = { accept(DishFeature.Msg.ShowReviewDialog) },
            modifier = Modifier
                .fillMaxWidth()
        )

        is ReviewUiState.ValueWithLoading -> Box(contentAlignment = Alignment.Center) {
            Reviews(
                reviews = reviews.reviewList,
                rating = rating,
                onAddReview = { accept(DishFeature.Msg.ShowReviewDialog) },
                modifier = Modifier
                    .fillMaxWidth()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        is ReviewUiState.Empty -> EmptyReviews { accept(DishFeature.Msg.ShowReviewDialog) }
    }
}


@Composable
fun Reviews(
    reviews: List<ReviewRes>,
    modifier: Modifier = Modifier,
    rating: Float = 0f,
    onAddReview: () -> Unit
) {
    val lightBgColor = Color("#33313B".toColorInt())
    Column(modifier = modifier.background(MaterialTheme.colorScheme.surface)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                "Отзывы",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 18.sp,
                style = TextStyle(fontWeight = FontWeight.Bold)
            )

            if (rating > 0) {
                Spacer(modifier = Modifier.width(16.dp))

                Icon(
                    modifier = Modifier.size(14.dp),
                    tint = MaterialTheme.colorScheme.secondary,
                    painter = painterResource(R.drawable.ic_baseline_star_24),
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "${round(rating * 100) / 100}/5",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 18.sp,
                    style = TextStyle(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            TextButton(
                onClick = { onAddReview() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = lightBgColor,
                    contentColor = Color.White
                ),
            ) {
                Text("Добавить отзыв")
            }
        }

        Column(modifier = Modifier.padding(8.dp)) {
            for (item in reviews) {
                ReviewItem(review = item)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun ReviewItem(review: ReviewRes, modifier: Modifier = Modifier) {
    val lightBgColor = Color("#33313B".toColorInt())
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = lightBgColor,
        shadowElevation = 2.dp
    ) {
        Column(modifier = modifier.padding(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val date = SimpleDateFormat("dd.MM.yy HH:mm", Locale.getDefault())
                    .run { format(Date(review.date)) }

                Text(
                    text = "${review.name},  $date",
                    modifier = Modifier.weight(1f),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = TextStyle(fontWeight = FontWeight.Bold)
                )

                Row {
                    for (i in 1..review.rating) {
                        Icon(
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.secondary,
                            painter = painterResource(R.drawable.ic_baseline_star_24),
                            contentDescription = null
                        )
                    }
                }
            }

            Text(
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyLarge,
                text = review.message,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
    }
}

@Composable
fun EmptyReviews(modifier: Modifier = Modifier, onShowReviewDialog: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 32.dp)
    ) {
        val lightBgColor = Color("#33313B".toColorInt())
        Text(
            text = "Отзывов о этом товаре пока нет.\n Но вы можете быть первым",
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        TextButton(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            onClick = onShowReviewDialog,
            colors = ButtonDefaults.buttonColors(
                containerColor = lightBgColor,
                contentColor = Color.White
            ),
        ) {
            Text("Добавить отзыв")
        }
    }
}

@Preview
@Composable
fun ReviewsPreview() {
    AppTheme {
        Reviews(reviews = emptyList(), rating = 2f, onAddReview = {})
    }
}

@Preview
@Composable
fun EmptyReviewsPreview() {
    AppTheme {
        EmptyReviews {}
    }
}

@Preview
@Composable
fun ReviewItemPreview() {
    AppTheme {
        ReviewItem(
            review = ReviewRes(
                "Екатерина",
                Date().time,
                2,
                "Lorem ipsum Lorem ipsum Lorem ipsum Lorem ipsum Lorem ipsum"
            )
        )
    }
}
