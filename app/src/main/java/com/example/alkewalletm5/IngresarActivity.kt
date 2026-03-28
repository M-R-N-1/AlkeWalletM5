package com.example.alkewalletm5

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.alkewalletm5.controller.DepositoController
import com.example.alkewalletm5.databinding.EnviarActivityBinding
import com.example.alkewalletm5.databinding.IngresarActivityBinding
import com.example.alkewalletm5.model.Deposito
import com.example.alkewalletm5.model.DepositoModel
import com.example.alkewalletm5.model.UsuarioModel

class IngresarActivity : AppCompatActivity() {

    private lateinit var binding: IngresarActivityBinding
    private lateinit var model: DepositoModel
    private lateinit var depositoController: DepositoController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = IngresarActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        model = DepositoModel()

        depositoController = DepositoController()

        binding.btnIngresarDinero.setOnClickListener {
            ejecutarDeposito()
        }
    }

    private fun ejecutarDeposito() {
        val textoMonto = binding.textIngresarDinero.text.toString().trim()

        if (textoMonto.isEmpty()) {
            displayMessage("El campo no puede estar vacío")
            return
        }

        val amount = textoMonto.toIntOrNull() ?: 0

        if (depositoController.saveDeposito(amount)) {
            val intent = Intent()
            intent.putExtra("nuevo_total", model.saldoActual)
            setResult(RESULT_OK, intent)
            displayMessage("Depósito realizado correctamente")
            finish()
        } else {
            displayMessage("El monto no es válido")
        }
    }

    private fun displayMessage(message: String?) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}