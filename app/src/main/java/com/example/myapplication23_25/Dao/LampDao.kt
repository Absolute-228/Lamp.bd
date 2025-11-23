package com.example.myapplication23_25.Dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.myapplication23_25.Entity.Lamp

@Dao
interface LampDao {
    @Query("SELECT * From Lamp")
    fun getAllLamps(): LiveData<List<Lamp>>

    @Insert
    suspend fun insert(lamp: Lamp)

    @Delete
    suspend fun delete(lamp: Lamp)
}