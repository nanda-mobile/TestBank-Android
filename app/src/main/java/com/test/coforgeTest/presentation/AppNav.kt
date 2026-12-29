package com.test.coforgeTest.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

private const val SPLASH = "splash"
private const val LOGIN = "login"
private const val HOME = "home"
private const val PAYMENTS = "payments"
private const val CARDS = "cards"
private const val PROFILE = "profile"

private val tabs = listOf(
    Triple(HOME, "Home", Icons.Filled.Home),
    Triple(PAYMENTS, "Payments", Icons.AutoMirrored.Filled.Send),
    Triple(CARDS, "Cards", Icons.Filled.ShoppingCart),
    Triple(PROFILE, "Profile", Icons.Filled.Person)
)

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val current = nav.currentBackStackEntryAsState().value?.destination?.route
    fun replace(from: String, to: String) = nav.navigate(to) { popUpTo(from) { inclusive = true } }

    Scaffold(bottomBar = {
        if (tabs.any { it.first == current }) NavigationBar {
            tabs.forEach { (route, label, icon) ->
                NavigationBarItem(
                    selected = current == route,
                    onClick = {
                        nav.navigate(route) {
                            popUpTo(HOME) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = { Icon(icon, contentDescription = null) },
                    label = { Text(label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, startDestination = SPLASH, modifier = Modifier.padding(padding)) {
            composable(SPLASH) { SplashScreen({ replace(SPLASH, if (it) HOME else LOGIN) }) }
            composable(LOGIN) { LoginScreen({ replace(LOGIN, HOME) }) }
            composable(HOME) { HomeScreen() }
            composable(PAYMENTS) { PlaceholderScreen("Payments","Transaction History") }
            composable(CARDS) { PlaceholderScreen("Cards","View Cards") }
            composable(PROFILE) { ProfileScreen({ replace(HOME, LOGIN) }) }
        }
    }
}