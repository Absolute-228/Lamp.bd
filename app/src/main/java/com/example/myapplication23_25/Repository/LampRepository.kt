package com.example.myapplication23_25.Repository

import androidx.lifecycle.LiveData
import com.example.myapplication23_25.Dao.LampDao
import com.example.myapplication23_25.Entity.Lamp

class LampRepository(private val lampDao: LampDao) {
    val allLamps: LiveData<List<Lamp>> = lampDao.getAllLamps()

    suspend fun insert(lamp: Lamp){
        lampDao.insert(lamp)
    }

    suspend fun delete(lamp: Lamp){
        lampDao.insert(lamp)
    }
}