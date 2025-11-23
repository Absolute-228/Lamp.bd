package com.example.myapplication23_25.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Manufacturer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)
