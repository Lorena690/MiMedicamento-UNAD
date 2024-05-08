package com.unad.mimedicamento

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.unad.mimedicamento.home.Home
import com.unad.mimedicamento.login.Login
import com.unad.mimedicamento.login.LoginViewModel
import com.unad.mimedicamento.routing.Screen
import com.unad.mimedicamento.signup.SignUp
import com.unad.mimedicamento.signup.SignUpViewModel
import com.unad.mimedicamento.ui.theme.MiMedicamentoTheme


class MainActivity : ComponentActivity() {

    private val auth: FirebaseAuth by lazy { Firebase.auth }

    override fun onCreate(savedInstanceState: Bundle?) {
        val currentUser = auth.currentUser
        val starDestination : String = if (currentUser != null) Screen.HOME.route else Screen.LOGIN.route
        super.onCreate(savedInstanceState)
        setContent {
            MiMedicamentoTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = starDestination){
                    composable(Screen.LOGIN.route){Login(Modifier, LoginViewModel(), navController ) }
                    composable(Screen.SIGNUP.route){SignUp(Modifier, SignUpViewModel(), navController ) }
                    composable(Screen.HOME.route){Home(navController)}
                }
            }
        }
    }
}