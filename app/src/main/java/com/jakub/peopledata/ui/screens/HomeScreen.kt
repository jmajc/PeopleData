package com.jakub.peopledata.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.jakub.peopledata.ui.Routes
import androidx.compose.material3.ExperimentalMaterial3Api
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(nav: NavHostController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PeopleData") }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { nav.navigate(Routes.ADD) },
                    icon = { Icon(Icons.Filled.PersonAdd, contentDescription = null) },
                    label = { Text("Dodaj") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { nav.navigate(Routes.LIST) },
                    icon = { Icon(Icons.Filled.List, contentDescription = null) },
                    label = { Text("Lista") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { nav.navigate(Routes.DELETE) },
                    icon = { Icon(Icons.Filled.Delete, contentDescription = null) },
                    label = { Text("Usuń") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { nav.navigate(Routes.ADD) }, modifier = Modifier.fillMaxWidth()) {
                Text("Dodaj osobę")
            }
            Button(onClick = { nav.navigate(Routes.LIST) }, modifier = Modifier.fillMaxWidth()) {
                Text("Wyświetl listę danych")
            }
            Button(onClick = { nav.navigate(Routes.DELETE) }, modifier = Modifier.fillMaxWidth()) {
                Text("Usuń osobę")
            }
        }
    }
}