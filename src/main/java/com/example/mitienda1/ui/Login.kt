package com.example.mitienda1.ui.login

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.mitienda1.R
import com.example.mitienda1.auth.AuthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

// Google
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.example.mitienda1.config.AdminConfig
import com.example.mitienda1.nav.NavGraph.Routes

@Composable
fun LoginScreen(navController: NavController, viewModel: AuthViewModel = viewModel()) {

    val context = LocalContext.current
    val token = stringResource(id = R.string.default_web_client_id)

    // Configuración Google Sign-In
    val gso = remember {
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(token)
            .requestEmail()
            .build()
    }

    val googleClient = remember {
        GoogleSignIn.getClient(context, gso)
    }

    val launcher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                val idToken = account.idToken

                if (idToken != null) {
                    viewModel.signInWithGoogle(idToken) { success ->
                        if (success) {
                            viewModel.signInWithGoogle(idToken) { success ->
                                if (success) {
                                    val user = FirebaseAuth.getInstance().currentUser
                                    val email = user?.email

                                    if (email == AdminConfig.ADMIN_EMAIL) {
                                        navController.navigate(Routes.Admin.route) {
                                            popUpTo(Routes.Login.route) { inclusive = true }
                                        }
                                    } else {
                                        navController.navigate(Routes.Home.route) {
                                            popUpTo(Routes.Login.route) { inclusive = true }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Pantalla de Login")

            Button(onClick = {
                val signInIntent: Intent = googleClient.signInIntent
                launcher.launch(signInIntent)
            }) {
                Text("Ingresar con Google")
            }
        }
    }
}