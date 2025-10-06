package com.example.coursesapp.navigation

import androidx.navigation.NavController
import com.example.coursesapp.R
import com.example.feature_auth.AuthNavigator
import javax.inject.Inject

class AuthNavigatorImpl @Inject constructor() : AuthNavigator {
    override fun navigateToMain(navController: NavController) {
        navController.navigate(R.id.action_global_courses_graph)
    }
}