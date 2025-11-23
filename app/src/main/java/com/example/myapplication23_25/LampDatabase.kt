package com.example.myapplication23_25

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication23_25.Dao.LampDao
import com.example.myapplication23_25.Dao.ManufacturerDao
import com.example.myapplication23_25.Dao.MaterialDao
import com.example.myapplication23_25.Entity.Lamp
import com.example.myapplication23_25.Entity.Manufacturer
import com.example.myapplication23_25.Entity.Material

@Database(entities = [Lamp::class, Manufacturer::class, Material::class], version = 1)
abstract class LampDatabase : RoomDatabase() {
    abstract fun lampDao(): LampDao
    abstract fun manufacturerDao(): ManufacturerDao
    abstract fun materialDao(): MaterialDao
}
