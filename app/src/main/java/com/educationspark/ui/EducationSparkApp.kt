
package com.educationspark.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.educationspark.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.educationspark.ui.screens.*

sealed class Screen(val route: String, val label: String) {
    data object Home : Screen("home", "Home")
    data object Courses : Screen("courses", "Courses")
    data object Contact : Screen("contact", "Contact")
    data object About : Screen("about", "About")
    data object Auth : Screen("auth", "Auth")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EducationSparkApp() {
    val nav = rememberNavController()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.educationspark_logo),
                            contentDescription = "EducationSpark logo",
                            modifier = Modifier.height(24.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("EducationSpark")
                    }
                },
                actions = {
                    TextButton(onClick = { nav.navigate(Screen.Home.route) }) { Text("Home") }
                    TextButton(onClick = { nav.navigate(Screen.Courses.route) }) { Text("Courses") }
                    TextButton(onClick = { nav.navigate(Screen.Contact.route) }) { Text("Contact") }
                    TextButton(onClick = { nav.navigate(Screen.About.route) }) { Text("About") }
                    Spacer(Modifier.width(12.dp))
                    FilledTonalButton(onClick = { nav.navigate(Screen.Auth.route) }) { Icon(Icons.Default.PersonAdd, null); Text("  Sign Up") }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { nav.navigate(Screen.Auth.route) }) { Icon(Icons.Default.Login, null); Text("  Login") }
                }
            )
        }
    ) { inner -> NavArea(nav, Modifier.padding(inner)) }
}

@Composable
private fun NavArea(nav: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = nav, startDestination = Screen.Home.route, modifier = modifier) {
        composable(Screen.Home.route) { HomeScreen(onEnroll = { nav.navigate(Screen.Courses.route) }, onExploreAbout = { nav.navigate(Screen.About.route) }) }
        composable(Screen.Courses.route) { CoursesScreen(onEnroll = { /* TODO */ }) }
        composable(Screen.Contact.route) { ContactScreen() }
        composable(Screen.About.route) { AboutScreen() }
        composable(Screen.Auth.route) { AuthScreen() }
    }
}
