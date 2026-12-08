package com.example.catcompanion.viewmodel

import androidx.lifecycle.ViewModel
import com.example.catcompanion.data.sampleCats
import com.example.catcompanion.data.model.Cat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CatViewModel : ViewModel() {

    private val _cats = MutableStateFlow(sampleCats)
    val cats: StateFlow<List<Cat>> = _cats
}