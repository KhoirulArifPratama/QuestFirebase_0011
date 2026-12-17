package com.example.myfirebase.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirebase.view.DetailSiswaScreen
import com.example.myfirebase.view.EditSiswaScreen
import com.example.myfirebase.view.EntrySiswaScreen
import com.example.myfirebase.view.HomeScreen
import com.example.myfirebase.view.route.DestinasiDetail
import com.example.myfirebase.view.route.DestinasiEdit
import com.example.myfirebase.view.route.DestinasiEntry
import com.example.myfirebase.view.route.DestinasiHome

/** Entry point navigasi aplikasi Data Siswa. */
@Composable
fun DataSiswaApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

private fun NavHostController.navigateKeHome() {
    navigate(DestinasiHome.route) {
        popUpTo(DestinasiHome.route) { inclusive = true }
        launchSingleTop = true
    }
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = {
                    navController.navigate("${DestinasiDetail.route}/$it")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = { navController.navigateKeHome() })
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.LongType })
        ) { backStackEntry ->
            val idSiswa = backStackEntry.arguments?.getLong(DestinasiDetail.itemIdArg) ?: 0L
            DetailSiswaScreen(
                idSiswa = idSiswa,
                navigateBack = { navController.navigateKeHome() },
                navigateToEdit = { id ->
                    navController.navigate("${DestinasiEdit.route}/$id")
                }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.LongType })
        ) { backStackEntry ->
            val idSiswa = backStackEntry.arguments?.getLong(DestinasiEdit.itemIdArg) ?: 0L
            EditSiswaScreen(
                idSiswa = idSiswa,
                navigateBack = { navController.navigateKeHome() }
            )
        }
    }
}




