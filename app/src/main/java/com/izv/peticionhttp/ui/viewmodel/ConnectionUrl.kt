package com.izv.peticionhttp.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.izv.peticionhttp.model.repository.FileRepository
import kotlinx.coroutines.launch

class ConnectionUrl : ViewModel() {

    private val repositorio = FileRepository()
    var urlIngresada by mutableStateOf("")

    var textoRespuesta by mutableStateOf("")

    fun enviarPeticion() {
        viewModelScope.launch {
            textoRespuesta = "Cargando..."

            val resultado = repositorio.httpGet(urlIngresada)

            textoRespuesta = resultado
        }
    }
}