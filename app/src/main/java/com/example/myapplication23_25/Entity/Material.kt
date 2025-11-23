package com.example.myapplication23_25.Entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Material(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String
)