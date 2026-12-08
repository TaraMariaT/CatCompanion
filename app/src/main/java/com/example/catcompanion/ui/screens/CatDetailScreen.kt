
package com.example.catcompanion.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.catcompanion.R
import com.example.catcompanion.data.model.Cat

@Composable
fun CatDetailScreen(
    cat: Cat?,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onBackClick) {
            Text(stringResource(R.string.back_button))
        }

        if (cat != null) {
            Text(
                text = cat.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(stringResource(R.string.cat_breed, cat.breed))
            Text(stringResource(R.string.cat_birth_date, cat.birthDate))
            Text(stringResource(R.string.cat_weight, cat.weight))
            Text(stringResource(R.string.cat_favorite_food, cat.favoriteFood))
        } else {
            Text(stringResource(R.string.cat_not_found))
        }
    }
}
