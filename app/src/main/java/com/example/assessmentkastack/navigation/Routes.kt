package com.example.assessmentkastack.navigation

sealed class Routes(val route: String) {
    object ValueProp : Routes("value_prop")
    object UserInfo : Routes("user_info")
    object Personality : Routes("personality")
    object Home : Routes("home")
}