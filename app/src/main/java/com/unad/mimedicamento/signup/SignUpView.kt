package com.unad.mimedicamento.signup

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
fun SignUp(
    modifier: Modifier = Modifier,
    signUpViewModel: SignUpViewModel,
    navController: NavHostController,
) {

    val email: String by signUpViewModel.email.observeAsState(initial = "")
    val password: String by signUpViewModel.password.observeAsState(initial = "")
    val name: String by signUpViewModel.name.observeAsState(initial = "")
    val isButtonEnable: Boolean by signUpViewModel.isButtonEnable.observeAsState(initial = false)
    var passwordHidden by rememberSaveable { mutableStateOf(true) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp), color = BlueBackground
    ) {
        ConstraintLayout(modifier = modifier.fillMaxSize()) {
            val (logo, title, userField, passwordField, nameField, button, buttonLogin) = createRefs()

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
                onValueChange = { userText ->
                    signUpViewModel.onRegisterChanged(
                        userText,
                        password,
                        name
                    )
                },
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
                value = name,
                onValueChange = { nameText ->
                    signUpViewModel.onRegisterChanged(
                        email,
                        password,
                        nameText
                    )
                },
                label = { Text(stringResource(R.string.firstName))  },
                singleLine = true,
                modifier = Modifier
                    .constrainAs(nameField) {
                        top.linkTo(userField.bottom, margin = 19.dp)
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
                    signUpViewModel.onRegisterChanged(
                        email,
                        passwordText,
                        name
                    )
                },
                singleLine = true,
                label = { Text(stringResource(R.string.contrasena)) },
                modifier = Modifier
                    .constrainAs(passwordField) {
                        top.linkTo(nameField.bottom, margin = 19.dp)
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
                    signUpViewModel.signUpUser { navController.navigate(Screen.HOME.route) }
                },
                modifier = Modifier.constrainAs(button) {
                    top.linkTo(passwordField.bottom, margin = 35.dp)
                    centerHorizontallyTo(parent)
                },
                enabled = isButtonEnable
            ) {
                Text(stringResource(R.string.acceder))
            }

            TextButton(onClick = {
                navController.navigate(Screen.LOGIN.route)
            },
                modifier = Modifier.constrainAs(buttonLogin) {
                    top.linkTo(button.bottom, margin = 10.dp)
                    centerHorizontallyTo(parent)
                }) {
                Text(stringResource(R.string.volver))
            }
        }

    }
}