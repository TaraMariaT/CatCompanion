
package com.example.catcompanion.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.catcompanion.data.sampleCats
import com.example.catcompanion.data.database.CatDatabase
import com.example.catcompanion.data.model.Cat
import com.example.catcompanion.data.model.CatWeight
import com.example.catcompanion.data.repository.CatRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CatViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CatRepository(
        CatDatabase.getDatabase(application).catDao()
    )

    val cats = repository.allCats.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        viewModelScope.launch {
            if (repository.getCatCount() == 0) {
                sampleCats.forEach { cat ->
                    repository.insertCat(cat)
                }
            }
        }
    }

    fun addCat(cat: Cat) {
        viewModelScope.launch {
            repository.insertCat(cat)
        }
    }

    fun updateCat(cat: Cat) {
        viewModelScope.launch {
            repository.updateCat(cat)
        }
    }

    fun deleteCat(cat: Cat) {
        viewModelScope.launch {
            repository.deleteCat(cat)
        }
    }

    fun addWeight(weight: CatWeight) {
        viewModelScope.launch {
            repository.addWeight(weight)
        }
    }
}
