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
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeletePersonScreen(nav: NavHostController, vm: PeopleViewModel) {
    var idText by remember { mutableStateOf("") }
    var info by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Usuń osobę") },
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = idText,
                onValueChange = { idText = it.filter { ch -> ch.isDigit() } },
                label = { Text("ID do usunięcia") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    info = null
                    val id = idText.toLongOrNull()
                    if (id == null) {
                        info = "Podaj poprawne ID."
                    } else {
                        vm.deleteById(id)
                        info = "Wysłano usunięcie ID=$id"
                        idText = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Usuń po ID") }

            OutlinedButton(
                onClick = {
                    vm.deleteAll()
                    info = "Usunięto wszystkie rekordy."
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Usuń wszystko") }

            if (info != null) Text(info!!)
        }
    }
}