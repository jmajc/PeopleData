package com.jakub.peopledata.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.jakub.peopledata.ui.viewmodel.PeopleViewModel
import com.jakub.peopledata.data.Validation

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPersonScreen(nav: NavHostController, vm: PeopleViewModel) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    var error by remember { mutableStateOf<String?>(null) }
    var saved by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Dodaj osobę") },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Wstecz")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            fun isValidEmail(s: String) = s.contains("@") && s.contains(".")

            OutlinedTextField(value = firstName, onValueChange = { firstName = it }, label = { Text("Imię") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Nazwisko") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = birthDate, onValueChange = { birthDate = it }, label = { Text("Data urodzenia (np. 2000-01-31)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Numer telefonu") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Adres") }, modifier = Modifier.fillMaxWidth())

            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error)
            }
            if (saved) {
                Text("Zapisano ✔", color = MaterialTheme.colorScheme.primary)
            }

            Button(
                onClick = {
                    saved = false
                    error = null

                    if (firstName.isBlank() || lastName.isBlank() || birthDate.isBlank() ||
                        phone.isBlank() || email.isBlank() || address.isBlank()
                    ) {
                        error = "Uzupełnij wszystkie pola."
                        return@Button
                    }
                    if (!Validation.isEmailValid(email.trim())) {
                        error = "Niepoprawny format e-mail."
                        return@Button
                    }

                    vm.addPerson(firstName, lastName, birthDate, phone, email, address)
                    saved = true

                    firstName = ""; lastName = ""; birthDate = ""; phone = ""; email = ""; address = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Zapisz")
            }
        }
    }
}