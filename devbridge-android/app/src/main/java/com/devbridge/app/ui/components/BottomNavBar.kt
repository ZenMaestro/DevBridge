package com.devbridge.app.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController

data class BottomNavItem(val route: String, val label: String, val iconRes: Int)

@Composable
fun BottomNavBar(items: List<BottomNavItem>, navController: NavController, currentRoute: String?) {
    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { navController.navigate(item.route) { launchSingleTop = true } },
                icon = { androidx.compose.material3.Icon(painter = painterResource(id = item.iconRes), contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}
