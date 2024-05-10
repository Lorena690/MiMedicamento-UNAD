package com.unad.mimedicamento.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.unad.mimedicamento.R
import com.unad.mimedicamento.routing.Screen

@Composable
fun Profile(modifier: Modifier, navController: NavHostController) {
    val auth = FirebaseAuth.getInstance()

    Column(modifier = modifier) {
        Text(text = "home")
        if (auth.currentUser != null) {
            Text(text = "Email: ${auth.currentUser!!.email}")
        }
        if (auth.currentUser != null) {
            Text(text = "Name: ${auth.currentUser!!.displayName}")
        }

        Button(
            onClick = {
                auth.signOut()
                navController.navigate(Screen.LOGIN.route)
            },
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Text(text = stringResource(R.string.cerrar_sesion))
        }
    }
}