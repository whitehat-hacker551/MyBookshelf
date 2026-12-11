package com.example.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.mybookshelf.data.repository.LocalBooksRepository
import com.example.mybookshelf.screens.addedit.AddEditScreen
import com.example.mybookshelf.screens.home.HomeScreen
import com.example.mybookshelf.screens.home.HomeViewModel
import com.example.mybookshelf.screens.login.LoginScreen
import com.example.mybookshelf.screens.login.LoginViewModel

@Composable
fun NavigationWrapper(){
    val backStack = rememberNavBackStack(Routes.Login)
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeAt(backStack.lastIndex) },
        entryProvider=  entryProvider {
                entry<Routes.Login> {
                    LoginScreen(LoginViewModel()){
                        nomUser ->
                        backStack.add(Routes.Home(nomUser))
                    }
                }
            entry<Routes.Home> { key ->
                HomeScreen(
                    name =key.nomUser,
                    onBack = { backStack.removeAt(backStack.lastIndex) },
                    goToAddScreen = {backStack.add(Routes.AddEdit)},
                    goToEditScreen={backStack.add(Routes.AddEdit)},
                    homeViewModel= HomeViewModel(LocalBooksRepository())
                )

            }
            entry<Routes.AddEdit> {
                AddEditScreen()
            }
        }
    )
}

