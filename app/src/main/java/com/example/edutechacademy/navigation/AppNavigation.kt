package com.example.edutechacademy.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.edutechacademy.ui.screens.*
import com.example.edutechacademy.ui.viewmodel.UserViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(navController, userViewModel)
        }
        composable(Screen.Register.route) {
            RegisterScreen(navController, userViewModel)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController, userViewModel)
        }
        composable(Screen.Courses.route) {
            CoursesScreen(navController)
        }
        composable(
            route = Screen.CourseDetail.route,
            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId")
            CourseDetailScreen(navController, courseId)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController, userViewModel)
        }
        composable(Screen.MyCourses.route) {
            MyCoursesScreen(navController)
        }
    }
}
