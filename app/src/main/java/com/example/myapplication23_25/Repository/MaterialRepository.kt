package com.example.myapplication23_25.Repository

import androidx.lifecycle.LiveData
import com.example.myapplication23_25.Dao.MaterialDao
import com.example.myapplication23_25.Entity.Material

class MaterialRepository(private val materialDao: MaterialDao) {
    val allMaterials: LiveData<List<Material>> = materialDao.getAllMaterials()

    suspend fun insert(material: Material){
        materialDao.insert(material)
    }
}