package com.example.rmp_savitsin_zd2_v1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "steps")
data class StepsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // Автогенерация
    val date: String,
    var steps: Int
)