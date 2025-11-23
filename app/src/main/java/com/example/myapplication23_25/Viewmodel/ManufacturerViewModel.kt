package com.example.myapplication23_25.Viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication23_25.Entity.Manufacturer
import com.example.myapplication23_25.Repository.ManufacturerRepositiry
import kotlinx.coroutines.launch

class ManufacturerViewModel(private val repositiry: ManufacturerRepositiry): ViewModel() {
    val allManufacturers: LiveData<List<Manufacturer>> = repositiry.allManufacturers

    fun insertManufacturer(manufacturer: Manufacturer) = viewModelScope.launch{
        repositiry.insert(manufacturer)
    }
}