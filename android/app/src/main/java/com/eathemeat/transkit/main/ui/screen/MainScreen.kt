package com.eathemeat.transkit.main.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.eathemeat.transkit.main.MainViewModel
import com.eathemeat.transkit.main.ui.icon.History
import com.eathemeat.transkit.main.ui.icon.JIcons
import com.eathemeat.transkit.main.ui.icon.Mine
import com.eathemeat.transkit.main.ui.icon.Transmit
import com.eathemeat.transkit.main.ui.theme.TransApplicationTheme

/**
 * author: PeterX
 * time: 2026/12/15 12:12
 */

@Composable
fun MainScreen (modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Column(modifier = Modifier.fillMaxSize()) {
        // 1. 页面内容区域：占据剩余全部空间
        NavHost(
            navController = navController,
            startDestination = "transmit",
            modifier = Modifier.weight(1f) // 核心：填充剩余空间
        ) {
            composable("transmit") { TransmitScreen() }
            composable("history") { HistoryScreen() }
            composable("profile") { MineScreen() }
        }

        // 2. 底部导航栏：固定在底部

        BottomNavigationBar(navController = navController)
    }

}


@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        // 假设你有一个包含路由、图标、标题的列表
        val items = listOf(
            Triple("transmit", JIcons.NAVIGATIOPN.Transmit, "首页"),
            Triple("search", JIcons.NAVIGATIOPN.History, "历史"),
            Triple("profile", JIcons.NAVIGATIOPN.Mine, "我的")
        )

        items.forEach { (route, icon, title) ->
            NavigationBarItem(
                modifier = Modifier.padding(top = 10.dp, bottom = 10.dp),
                icon = { Icon(icon, contentDescription = title) },
                label = { Text(title) },
                selected = currentRoute == route,
                onClick = {
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun MainScreenPreview() {
    TransApplicationTheme {
        MainScreen()
    }
}