package com.example.termometroapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color


class MainActivity : AppCompatActivity() {
    private lateinit var etTemperatura: EditText
    private lateinit var btnVerificar: Button
    private lateinit var tvResultado: TextView

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTemperatura = findViewById(R.id.eTemperatura)
        btnVerificar = findViewById(R.id.btnVerificar)
        tvResultado = findViewById(R.id.tvResultado)

        viewModel.estado.observe(this) { nuevoEstado ->
            tvResultado.text = nuevoEstado
        }

        viewModel.esAlerta.observe(this) { alerta ->
            val color = if (alerta) Color.RED else Color.BLUE
            tvResultado.setTextColor(color)
        }

        btnVerificar.setOnClickListener {
            val temp = etTemperatura.text.toString()
            viewModel.verificarTemperatura(temp)
        }
    }
}