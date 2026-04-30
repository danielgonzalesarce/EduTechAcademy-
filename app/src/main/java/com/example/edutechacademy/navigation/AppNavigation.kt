package com.example.edutechacademy.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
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
        startDestination = Screen.Login.route,
        enterTransition = {
            slideInHorizontally(initialOffsetX = { it }, animationSpec = tween(500)) + 
            fadeIn(animationSpec = tween(500))
        },
        exitTransition = {
            slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(500)) + 
            fadeOut(animationSpec = tween(500))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(500))
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(500))
        }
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
            CoursesScreen(navController, userViewModel)
        }
        composable(
            route = Screen.CourseDetail.route,
            arguments = listOf(navArgument("courseId") { type = NavType.StringType })
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId")
            CourseDetailScreen(navController, userViewModel, courseId)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController, userViewModel)
        }
        composable(Screen.MyCourses.route) {
            MyCoursesScreen(navController, userViewModel)
        }
    }
}
