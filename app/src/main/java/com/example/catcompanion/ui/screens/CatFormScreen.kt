
package com.example.catcompanion.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.catcompanion.R
import com.example.catcompanion.data.model.Cat
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale
import androidx.compose.material3.SelectableDates

private val finnishDateFormatter =
    DateTimeFormatter.ofPattern("d.M.yyyy", Locale("fi", "FI"))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatFormScreen(
    cat: Cat? = null,
    onSave: (Cat) -> Unit,
    onBackClick: () -> Unit
) {
    var name by remember(cat?.id) { mutableStateOf(cat?.name ?: "") }
    var breed by remember(cat?.id) { mutableStateOf(cat?.breed ?: "") }
    var weight by remember(cat?.id) {
        mutableStateOf(cat?.weight?.toString() ?: "")
    }
    var favoriteFood by remember(cat?.id) {
        mutableStateOf(cat?.favoriteFood ?: "")
    }
    var birthDate by remember(cat?.id) {
        mutableStateOf(
            cat?.birthDate?.let { LocalDate.parse(it) }
        )
    }

    var showDatePicker by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(
                if (cat == null) R.string.add_cat_title
                else R.string.edit_cat_title
            ),
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it; showError = false },
            label = { Text(stringResource(R.string.cat_name)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = birthDate?.format(finnishDateFormatter) ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(stringResource(R.string.cat_birth_date_input)) },
            placeholder = { Text(stringResource(R.string.select_birth_date)) },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker = true },
            enabled = true
        )

        Button(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.choose_date))
        }

        OutlinedTextField(
            value = breed,
            onValueChange = { breed = it },
            label = { Text(stringResource(R.string.cat_breed_input)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it; showError = false },
            label = { Text(stringResource(R.string.cat_weight_input)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            )
        )

        OutlinedTextField(
            value = favoriteFood,
            onValueChange = { favoriteFood = it },
            label = { Text(stringResource(R.string.cat_favorite_food_input)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (showError) {
            Text(
                text = stringResource(R.string.add_cat_error),
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                val parsedWeight = weight.replace(',', '.').toDoubleOrNull()

                if (
                    name.isNotBlank() &&
                    birthDate != null &&
                    breed.isNotBlank() &&
                    parsedWeight != null &&
                    parsedWeight > 0 &&
                    favoriteFood.isNotBlank()
                ) {
                    onSave(
                        Cat(
                            id = cat?.id ?: 0,
                            name = name.trim(),
                            birthDate = birthDate.toString(),
                            breed = breed.trim(),
                            weight = parsedWeight,
                            favoriteFood = favoriteFood.trim()
                        )
                    )
                } else {
                    showError = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.save_button))
        }

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.back_button))
        }
    }

    if (showDatePicker) {
        val initialMillis = birthDate
            ?.atStartOfDay(ZoneOffset.UTC)
            ?.toInstant()
            ?.toEpochMilli()

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = initialMillis,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val date = Instant.ofEpochMilli(utcTimeMillis)
                        .atZone(ZoneOffset.UTC)
                        .toLocalDate()

                    return !date.isAfter(LocalDate.now())
                }
            }
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        birthDate = datePickerState.selectedDateMillis?.let {
                            Instant.ofEpochMilli(it)
                                .atZone(ZoneOffset.UTC)
                                .toLocalDate()
                        }
                        showDatePicker = false
                    },
                    enabled = datePickerState.selectedDateMillis != null
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
