package com.example.kpmgassessment.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Main : Screen("main")
    object AccountDetail : Screen("account_detail/{accountId}") {
        fun createRoute(accountId: String) = "account_detail/$accountId"
    }
}

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    object Home : BottomNavItem(
        route = "home",
        title = "Home",
        icon = Icons.Default.Home,
        contentDescription = "Home screen with account summary"
    )

    object Payments : BottomNavItem(
        route = "payments",
        title = "Payments",
        icon = Icons.Default.SwapHoriz,
        contentDescription = "Payments and transfers"
    )

    object Cards : BottomNavItem(
        route = "cards",
        title = "Cards",
        icon = Icons.Default.CreditCard,
        contentDescription = "Managed cards and security"
    )

    object Profile : BottomNavItem(
        route = "profile",
        title = "Profile",
        icon = Icons.Default.Person,
        contentDescription = "Customer profile and logout options"
    )
}

val bottomNavItems = listOf(
    BottomNavItem.Home,
    BottomNavItem.Payments,
    BottomNavItem.Cards,
    BottomNavItem.Profile
)
