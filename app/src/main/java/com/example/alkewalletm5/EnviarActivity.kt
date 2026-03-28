package com.example.alkewalletm5

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.alkewalletm5.controller.DepositoController
import com.example.alkewalletm5.databinding.EnviarActivityBinding
import com.example.alkewalletm5.databinding.HomeActivityBinding
import com.example.alkewalletm5.model.Deposito
import com.example.alkewalletm5.model.DepositoModel
import com.example.alkewalletm5.model.SaldoModel.saldo
import com.example.alkewalletm5.model.UsuarioModel

class EnviarActivity : AppCompatActivity() {

    private lateinit var binding: EnviarActivityBinding

    private val depositoController = DepositoController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = EnviarActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviarDinero.setOnClickListener {
            ejecutarRetiro()
        }
    }

    private fun ejecutarRetiro() {
        val textoMonto = binding.textEnviarDinero.text.toString().trim()

        if (textoMonto.isEmpty()) {
            displayMessage("El campo no puede estar vacío")
            return
        }

        val amount = textoMonto.toIntOrNull() ?: 0

        if (amount <= 0) {
            displayMessage("El monto no es válido")
            return
        }

        if (depositoController.saveRetiro(amount)) {
            val nuevoSaldoTotal = depositoController.obtenerSaldoActual()
            val returnIntent = Intent()
            returnIntent.putExtra("nuevo_total", nuevoSaldoTotal)
            setResult(RESULT_OK, returnIntent)
            displayMessage("Transferencia realizada correctamente")
            finish()
        } else {
            displayMessage("Saldo insuficiente para transferir")
        }
    }

    private fun displayMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}