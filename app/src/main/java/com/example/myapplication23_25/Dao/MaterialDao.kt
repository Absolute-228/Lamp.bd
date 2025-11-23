package com.example.myapplication23_25.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.myapplication23_25.Entity.Material

@Dao
interface MaterialDao {
    @Query("Select * from Material")

    fun getAllMaterials(): LiveData<List<Material>>

    @Insert
    suspend fun insert(material: Material)

    @Delete
    suspend fun delete(material: Material)
}