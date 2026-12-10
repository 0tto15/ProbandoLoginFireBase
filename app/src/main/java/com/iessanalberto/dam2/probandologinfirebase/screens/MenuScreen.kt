package com.iessanalberto.dam2.probandologinfirebase.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iessanalberto.dam2.probandologinfirebase.views.MenuViewModel


@Composable
fun MenuScreen( onBackButton: () -> Unit ){
    Scaffold() { innerPadding ->
        MenuScreenBodyContent( modifier = Modifier.padding(paddingValues = innerPadding),
            onBackButton = onBackButton, // Pasamos la funcion para que el de abajo la pueda llamar
        )
    }
}

@Composable
fun MenuScreenBodyContent(modifier: Modifier, onBackButton: () -> Unit) {
    val menuViewModel: MenuViewModel = viewModel()
    val menuState by menuViewModel.menuState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        OutlinedTextField(
            value = menuState.nombre,
            onValueChange = {menuViewModel.onNombreChanged(nombre = it)},
            label = {Text(text = "Introduce nombre")}
        )
        Spacer(modifier = Modifier.height(30.dp))

        // Boton buscar
        if (menuState.isLoading){
            CircularProgressIndicator(modifier = Modifier.size(200.dp))
        } else {
            Button(onClick = {menuViewModel.buscar()}) {
                Text(text = "Buscar")
            }
        }
        // Boton insertar
        if (menuState.isLoading){
            CircularProgressIndicator(modifier = Modifier.size(200.dp))
        } else {
            Button(onClick = {menuViewModel.insertar()}) {
                Text(text = "Insertar")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        Text(text = menuState.apellidos)
    }
}