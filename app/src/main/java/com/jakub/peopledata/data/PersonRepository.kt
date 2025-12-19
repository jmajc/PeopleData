package com.jakub.peopledata.data

import com.jakub.peopledata.data.db.PersonDao
import com.jakub.peopledata.data.model.PersonEntity
import kotlinx.coroutines.flow.Flow

class PersonRepository(private val dao: PersonDao) {
    fun observeAll(): Flow<List<PersonEntity>> = dao.observeAll()

    suspend fun add(person: PersonEntity) = dao.insert(person)

    suspend fun deleteById(id: Long) = dao.deleteById(id)

    suspend fun deleteAll() = dao.deleteAll()
}