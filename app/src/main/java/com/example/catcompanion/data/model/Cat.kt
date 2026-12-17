
package com.example.catcompanion.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cats")
data class Cat(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val birthDate: String,
    val breed: String,
    val weight: Double,
    val favoriteFood: String,
    val imagePath: String? = null
)
