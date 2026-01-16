package com.izv.peticionhttp.ui.compose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.izv.peticionhttp.ui.viewmodel.ConnectionUrl

@Composable
fun GetUrl(
    viewModel: ConnectionUrl,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = viewModel.urlIngresada,
            onValueChange = { viewModel.urlIngresada = it },
            label = { Text("URL") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { viewModel.enviarPeticion() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ENVIAR PETICIÓN")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = viewModel.textoRespuesta)
    }
}