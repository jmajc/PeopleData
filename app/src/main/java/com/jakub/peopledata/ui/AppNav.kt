package com.jakub.peopledata.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.jakub.peopledata.ui.screens.AddPersonScreen
import com.jakub.peopledata.ui.screens.DeletePersonScreen
import com.jakub.peopledata.ui.screens.HomeScreen
import com.jakub.peopledata.ui.screens.PeopleListScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jakub.peopledata.ui.viewmodel.PeopleViewModel

object Routes {
    const val HOME = "home"
    const val ADD = "add"
    const val LIST = "list"
    const val DELETE = "delete"
}

@Composable
fun AppNav(nav: NavHostController, modifier: Modifier = Modifier) {
    val vm: PeopleViewModel = viewModel()

    NavHost(navController = nav, startDestination = Routes.HOME, modifier = modifier) {
        composable(Routes.HOME) { HomeScreen(nav) }
        composable(Routes.ADD) { AddPersonScreen(nav, vm) }
        composable(Routes.LIST) { PeopleListScreen(nav, vm) }
        composable(Routes.DELETE) { DeletePersonScreen(nav, vm) }
    }
}