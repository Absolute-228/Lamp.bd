package com.example.myapplication23_25.Viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication23_25.Entity.Material
import com.example.myapplication23_25.Repository.MaterialRepository
import kotlinx.coroutines.launch

class MaterialViewModel(private val repository: MaterialRepository): ViewModel() {
    val allMaterials: LiveData<List<Material>> = repository.allMaterials

    fun insertMaterial(material: Material) = viewModelScope.launch {
        repository.insert(material)
    }
}