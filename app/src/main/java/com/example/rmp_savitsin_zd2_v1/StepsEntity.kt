package com.example.rmp_savitsin_zd2_v1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "steps")
data class StepsEntity(
    @PrimaryKey val id: Int = 1,
    val date: String,
    var steps: Int
)
