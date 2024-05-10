package com.unad.mimedicamento.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.navigation.NavHostController
import com.unad.mimedicamento.R
import com.unad.mimedicamento.routing.Screen
import com.unad.mimedicamento.ui.theme.BlueBackground
import com.unad.mimedicamento.ui.theme.Purple80
import com.unad.mimedicamento.ui.theme.Typography

@Composable
fun Login(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel,
    navController: NavHostController,
) {

    val email: String by loginViewModel.email.observeAsState(initial = "")
    val password: String by loginViewModel.password.observeAsState(initial = "")
    val isLoginEnable: Boolean by loginViewModel.isLoginEnable.observeAsState(initial = false)
    var passwordHidden by rememberSaveable { mutableStateOf(true) }
    val context = LocalContext.current

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp), color = BlueBackground
    ) {
        ConstraintLayout(modifier = modifier.fillMaxSize()) {
            val (logo, title, userField, passwordField, button, buttonCrearCuenta) = createRefs()

            Image(painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo image",
                modifier = Modifier
                    .constrainAs(logo) {
                        top.linkTo(parent.top, margin = 50.dp)
                        centerHorizontallyTo(parent)
                    }
                    .size(184.dp))

            Text(text = stringResource(R.string.app_name),
                style = Typography.titleLarge,
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(logo.bottom, margin = 56.dp)
                    centerHorizontallyTo(parent)
                })

            TextField(
                value = email,
                onValueChange = { userText -> loginViewModel.onLoginChanged(userText, password) },
                label = { Text(stringResource(R.string.correo_electr_nico)) },
                singleLine = true,
                modifier = Modifier
                    .constrainAs(userField) {
                        top.linkTo(title.bottom, margin = 28.dp)
                        centerHorizontallyTo(parent)
                    }
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.baseline_person_24),
                        contentDescription = null
                    )
                },
            )

            TextField(
                value = password,
                onValueChange = { passwordText ->
                    loginViewModel.onLoginChanged(
                        email,
                        passwordText
                    )
                },
                singleLine = true,
                label = { Text(stringResource(R.string.contrasena)) },
                modifier = Modifier
                    .constrainAs(passwordField) {
                        top.linkTo(userField.bottom, margin = 19.dp)
                        centerHorizontallyTo(parent)
                    }
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.baseline_password_24),
                        contentDescription = null
                    )
                },
                visualTransformation = if (passwordHidden) PasswordVisualTransformation() else VisualTransformation.None,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passwordHidden = !passwordHidden }) {
                        val visibilityIcon =
                            if (passwordHidden) painterResource(R.drawable.baseline_visibility_24) else painterResource(
                                R.drawable.baseline_visibility_off_24
                            )
                        val description =
                            if (passwordHidden) "Show password" else "Hide password"
                        Icon(painter = visibilityIcon, contentDescription = description)
                    }
                })

            Button(
                onClick = {
                    loginViewModel.login { navController.navigate(Screen.HOME.route) }
                },
                modifier = Modifier.constrainAs(button) {
                    top.linkTo(passwordField.bottom, margin = 35.dp)
                    centerHorizontallyTo(parent)
                },
                enabled = isLoginEnable
            ) {
                Text(stringResource(R.string.acceder))
            }

            TextButton(onClick = {
                navController.navigate(Screen.SIGNUP.route)
            },
                modifier = Modifier.constrainAs(buttonCrearCuenta) {
                    top.linkTo(button.bottom, margin = 10.dp)
                    centerHorizontallyTo(parent)
                }) {
                Text(stringResource(R.string.crear_cuenta))
            }
        }
    }
}