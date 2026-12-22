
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
import java.time.LocalDate
import java.time.Period

@Composable
fun CatDetailScreen(
    cat: Cat?,
    onBackClick: () -> Unit,
    onEditClick: (Int) -> Unit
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

            val age = runCatching {
                Period.between(
                    LocalDate.parse(cat.birthDate),
                    LocalDate.now()
                )
            }.getOrNull()

            Text(stringResource(R.string.cat_breed, cat.breed))

            Text(
                stringResource(
                    R.string.cat_birth_date,
                    LocalDate.parse(cat.birthDate)
                        .format(
                            java.time.format.DateTimeFormatter.ofPattern("d.M.yyyy")
                        )
                )
            )

            if (age != null && !age.isNegative) {
                Text(stringResource(R.string.cat_age, age.years))
            }

            Text(stringResource(R.string.cat_weight, cat.weight))
            Text(stringResource(R.string.cat_favorite_food, cat.favoriteFood))

            Button(onClick = { onEditClick(cat.id) }) {
                Text(stringResource(R.string.cat_edit_button))
            }
        } else {
            Text(stringResource(R.string.cat_not_found))
        }
    }
}
