package com.jakub.peopledata.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.jakub.peopledata.data.model.PersonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Insert
    suspend fun insert(person: PersonEntity)

    @Query("SELECT * FROM people ORDER BY id DESC")
    fun observeAll(): Flow<List<PersonEntity>>

    @Query("DELETE FROM people WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM people")
    suspend fun deleteAll()
}