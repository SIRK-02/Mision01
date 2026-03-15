package com.example.termometroapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _estado = MutableLiveData<String>()
    val estado: LiveData<String> get() = _estado

    private val _esAlerta = MutableLiveData<Boolean>()
    val esAlerta: LiveData<Boolean> get() = _esAlerta

    fun verificarTemperatura(tempInput: String) {
        val temp = tempInput.toDoubleOrNull()

        if (temp == null) {
            _estado.value = "Ingresa un valor valido"
            _esAlerta.value = false
            return
        }

        if (temp <= 80) {
            _estado.value ="Normal"
            _esAlerta.value = false
        } else {
            _estado.value = "Alerta: Sobrecalentamiento"
            _esAlerta.value = true
        }
    }
}