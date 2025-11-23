package com.example.myapplication23_25.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.myapplication23_25.Entity.Manufacturer

@Dao
interface ManufacturerDao {
    @Query("Select * from Manufacturer")
    fun getAllManufacturers(): LiveData<List<Manufacturer>>
    @Insert
    suspend fun insert(manufacturer: Manufacturer)
}