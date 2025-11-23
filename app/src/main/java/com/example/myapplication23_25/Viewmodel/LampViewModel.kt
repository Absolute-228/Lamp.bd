package com.example.myapplication23_25.Viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication23_25.Entity.Lamp
import com.example.myapplication23_25.Repository.LampRepository
import kotlinx.coroutines.launch

class LampViewModel(private val repository: LampRepository): ViewModel() {
    val allLamps: LiveData<List<Lamp>> = repository.allLamps

    fun insertLump(lamp: Lamp) = viewModelScope.launch{
        repository.insert(lamp)
    }

    fun deleteLump(lamp: Lamp) = viewModelScope.launch {
        repository.delete(lamp)
    }

}


