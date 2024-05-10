package com.unad.mimedicamento.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.unad.mimedicamento.R
import com.unad.mimedicamento.formula.Formula
import com.unad.mimedicamento.notifications.Notifications
import com.unad.mimedicamento.profile.Profile
import com.unad.mimedicamento.routing.Screen
import com.unad.mimedicamento.ui.theme.BlueBackground

@Composable
fun Home(navController: NavHostController) {
    var selectedItem by remember { mutableIntStateOf(0) }
    val items = listOf("Notificaciones", "Formula", "Perfil")
    val icons = listOf(
        rememberVectorPainter(Icons.Filled.Notifications),
        painterResource(R.drawable.medication_24dp),
        rememberVectorPainter(Icons.Filled.Person)
    )
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp), color = BlueBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            when (val selectedTab = items[selectedItem]) {
                "Notificaciones" -> Notifications(Modifier.weight(1f))
                "Perfil" -> Profile(Modifier.weight(1f), navController)
                "Formula" -> Formula(Modifier.weight(1f))
                else -> error("Unknown tab: $selectedTab")
            }

            NavigationBar(
                modifier = Modifier.fillMaxWidth()
            ) {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(icons[index], contentDescription = item) },
                        label = { Text(item) },
                        selected = selectedItem == index,
                        onClick = { selectedItem = index }
                    )
                }
            }
        }
    }
}

