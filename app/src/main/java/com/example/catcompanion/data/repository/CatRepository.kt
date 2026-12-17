package com.example.catcompanion.data.repository

import com.example.catcompanion.data.database.CatDao
import com.example.catcompanion.data.model.Cat
import com.example.catcompanion.data.model.CatWeight

class CatRepository(
    private val catDao: CatDao
) {
    val allCats = catDao.getAllCats()

    fun getCatById(catId: Int) = catDao.getCatById(catId)

    fun getWeightHistory(catId: Int) =
        catDao.getWeightHistory(catId)

    suspend fun insertCat(cat: Cat) {
        catDao.insertCat(cat)
    }

    suspend fun updateCat(cat: Cat) {
        catDao.updateCat(cat)
    }

    suspend fun deleteCat(cat: Cat) {
        catDao.deleteCat(cat)
    }

    suspend fun addWeight(weight: CatWeight) {
        catDao.insertWeight(weight)
    }

    suspend fun getCatCount(): Int {
        return catDao.getCatCount()
    }
}
