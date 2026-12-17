
package com.example.catcompanion.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.catcompanion.data.model.Cat
import com.example.catcompanion.data.model.CatWeight
import kotlinx.coroutines.flow.Flow

@Dao
interface CatDao {
    @Query("SELECT * FROM cats ORDER BY name ASC")
    fun getAllCats(): Flow<List<Cat>>

    @Query("SELECT * FROM cats WHERE id = :catId")
    fun getCatById(catId: Int): Flow<Cat?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCat(cat: Cat)

    @Update
    suspend fun updateCat(cat: Cat)

    @Delete
    suspend fun deleteCat(cat: Cat)

    @Query("SELECT * FROM cat_weights WHERE catId = :catId ORDER BY date DESC")
    fun getWeightHistory(catId: Int): Flow<List<CatWeight>>

    @Insert
    suspend fun insertWeight(weight: CatWeight)

    @Query("SELECT COUNT(*) FROM cats")
    suspend fun getCatCount(): Int
}
