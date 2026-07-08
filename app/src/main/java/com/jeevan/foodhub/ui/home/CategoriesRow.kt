package com.jeevan.foodhub.ui.home

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val categories = listOf(
    "🍕 Pizza",
    "🍔 Burger",
    "🥤 Drinks",
    "🍰 Desserts",
    "🌮 Mexican",
    "🍜 Chinese"
)

@Composable
fun CategoriesRow() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        categories.forEach {

            AssistChip(
                onClick = {},
                label = {
                    Text(it)
                }
            )

        }

    }

}