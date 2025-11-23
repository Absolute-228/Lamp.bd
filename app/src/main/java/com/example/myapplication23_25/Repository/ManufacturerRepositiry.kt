package com.example.myapplication23_25.Repository

import androidx.lifecycle.LiveData
import com.example.myapplication23_25.Dao.ManufacturerDao
import com.example.myapplication23_25.Entity.Manufacturer

class ManufacturerRepositiry(private val manufacturerDao: ManufacturerDao) {
    val allManufacturers: LiveData<List<Manufacturer>> = manufacturerDao.getAllManufacturers()

    suspend fun insert(manufacturer: Manufacturer){
        manufacturerDao.insert(manufacturer)
    }
}