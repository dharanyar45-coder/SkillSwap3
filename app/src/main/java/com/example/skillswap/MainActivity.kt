package com.example.skillswap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SkillSwapApp()
        }
    }
}

/* ================= NAVIGATION ROOT ================= */

@Composable
fun SkillSwapApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home/{user}") { backStack ->
            val user = backStack.arguments?.getString("user") ?: ""
            HomeScreen(navController, user)
        }

        composable("profile/{user}") { backStack ->
            val user = backStack.arguments?.getString("user") ?: ""
            ProfileScreen(navController, user)
        }

        composable("createPost/{user}") { backStack ->
            val user = backStack.arguments?.getString("user") ?: ""
            CreatePostScreen(navController, user)
        }

        composable("offers/{user}") { backStack ->
            val user = backStack.arguments?.getString("user") ?: ""
            OffersScreen(navController, user)
        }
    }
}

/* ================= SIMPLE AUTH (IN MEMORY) ================= */

object FakeAuth {
    var users = mutableMapOf<String, String>() // email -> password
    var currentUser = ""
}

/* ================= LOGIN ================= */

@Composable
fun LoginScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("LOGIN", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        TextField(email, { email = it }, label = { Text("Email") })
        Spacer(Modifier.height(8.dp))
        TextField(pass, { pass = it }, label = { Text("Password") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            if (FakeAuth.users[email] == pass) {
                FakeAuth.currentUser = email
                navController.navigate("home/$email")
            } else {
                error = "Invalid login"
            }
        }) {
            Text("Login")
        }

        TextButton(onClick = {
            navController.navigate("register")
        }) {
            Text("Create Account")
        }

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }
    }
}

/* ================= REGISTER ================= */

@Composable
fun RegisterScreen(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("REGISTER")

        Spacer(Modifier.height(16.dp))

        TextField(email, { email = it }, label = { Text("Email") })
        Spacer(Modifier.height(8.dp))
        TextField(pass, { pass = it }, label = { Text("Password") })

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            FakeAuth.users[email] = pass
            navController.navigate("login")
        }) {
            Text("Register")
        }
    }
}

/* ================= HOME ================= */

@Composable
fun HomeScreen(navController: NavHostController, user: String) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("WELCOME $user")

        Spacer(Modifier.height(20.dp))

        Button(onClick = { navController.navigate("profile/$user") }) {
            Text("Profile")
        }

        Button(onClick = { navController.navigate("createPost/$user") }) {
            Text("Create Post")
        }

        Button(onClick = { navController.navigate("offers/$user") }) {
            Text("Offers")
        }

        Button(onClick = {
            navController.navigate("login") {
                popUpTo(0)
            }
        }) {
            Text("Logout")
        }
    }
}

/* ================= PROFILE ================= */

@Composable
fun ProfileScreen(navController: NavHostController, user: String) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("PROFILE")
        Text("User: $user")

        Spacer(Modifier.height(20.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}

/* ================= CREATE POST ================= */

@Composable
fun CreatePostScreen(navController: NavHostController, user: String) {
    var text by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("CREATE POST")

        TextField(text, { text = it }, label = { Text("What do you need?") })

        Button(onClick = { navController.popBackStack() }) {
            Text("Post")
        }
    }
}

/* ================= OFFERS ================= */

@Composable
fun OffersScreen(navController: NavHostController, user: String) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("OFFERS SCREEN")

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
