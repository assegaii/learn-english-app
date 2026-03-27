package ru.tiredcat.learnenglishapp.navigation

sealed class Screen(val route: String){
    object Welcome: Screen("welcome")
    object Quiz: Screen("quiz")
}