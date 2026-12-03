package com.example.rmp_savitsin_zd2_v1

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface StepsDao {

    @Query("SELECT * FROM steps WHERE date = :date LIMIT 1")
    fun getStepsByDate(date: String): StepsEntity?

    @Insert
    fun insert(steps: StepsEntity)

    @Update
    fun update(steps: StepsEntity)

    @Delete
    fun delete(steps: StepsEntity)
}