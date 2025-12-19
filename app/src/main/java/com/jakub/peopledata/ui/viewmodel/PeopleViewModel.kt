package com.jakub.peopledata.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jakub.peopledata.data.PersonRepository
import com.jakub.peopledata.data.db.DbProvider
import com.jakub.peopledata.data.model.PersonEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import android.util.Log

class PeopleViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: PersonRepository =
        PersonRepository(DbProvider.get(app).personDao())

    val people: StateFlow<List<PersonEntity>> =
        repo.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addPerson(
        firstName: String,
        lastName: String,
        birthDate: String,
        phone: String,
        email: String,
        address: String
    ) {
        viewModelScope.launch {
            Log.d("PeopleData", "addPerson: $firstName $lastName | $birthDate | $phone | $email | $address")
            repo.add(
                PersonEntity(
                    firstName = firstName.trim(),
                    lastName = lastName.trim(),
                    birthDate = birthDate.trim(),
                    phone = phone.trim(),
                    email = email.trim(),
                    address = address.trim()
                )
            )
        }
    }

    fun deleteById(id: Long) {
        Log.d("PeopleData", "deleteById: $id")
        viewModelScope.launch { repo.deleteById(id) }
    }

    fun deleteAll() {
        Log.d("PeopleData", "deleteAll")
        viewModelScope.launch { repo.deleteAll() }
    }
}