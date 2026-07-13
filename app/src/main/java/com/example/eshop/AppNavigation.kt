package com.example.eshop

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.eshop.pages.CategoryProductsPage
import com.example.eshop.pages.CheckoutPage
import com.example.eshop.pages.OrdersPage
import com.example.eshop.pages.ProductDetailsPage
import com.example.eshop.pages.SearchPage
import com.example.eshop.screen.AuthScreen
import com.example.eshop.screen.HomeScreen
import com.example.eshop.screen.LoginScreen
import com.example.eshop.screen.SignUpScreen
import com.example.eshop.screen.SplashScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

    val navController = rememberNavController()
    GlobalNavigation.navController = navController


//    val isLoggedIn = Firebase.auth.currentUser != null
//
//    val firstPage = if (isLoggedIn) "home" else "auth"

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(modifier)
        }
        composable("auth") {
            AuthScreen(modifier, navController)
        }

        composable("login") {
            LoginScreen(modifier, navController)
        }

        composable("signup") {
            SignUpScreen(modifier, navController)
        }

        composable("home") {
            HomeScreen(modifier, navController)
        }

        composable("category-products/{categoryId}") {
            val categoryId = it.arguments?.getString("categoryId")
            CategoryProductsPage(modifier, categoryId ?: "")
        }

        composable("product-details/{productId}") {
            val productId = it.arguments?.getString("productId")
            ProductDetailsPage(modifier, productId ?: "")
        }

        composable("checkout") {
            CheckoutPage(modifier)
        }

        composable("orders") {
            OrdersPage(modifier)
        }

        composable("search"){
            SearchPage(modifier)
        }
    }
}

object GlobalNavigation {
    lateinit var navController: NavHostController
}