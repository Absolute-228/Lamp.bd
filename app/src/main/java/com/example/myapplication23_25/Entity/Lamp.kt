package com.example.myapplication23_25.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Lamp(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String = "",
    val manufacturerId: Int = 1,
    val materialId: Int = 1,
    val price: Double = 0.0
)
