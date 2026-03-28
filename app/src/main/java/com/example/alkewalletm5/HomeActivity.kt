package com.example.alkewalletm5

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.alkewalletm5.controller.DepositoController
import com.example.alkewalletm5.databinding.HomeActivityBinding
import com.example.alkewalletm5.databinding.LogeoActivityBinding
import com.example.alkewalletm5.model.DepositoModel
import com.example.alkewalletm5.model.SaldoModel
import com.example.alkewalletm5.model.UsuarioModel

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: HomeActivityBinding
    private lateinit var model: DepositoModel
    private lateinit var controller: DepositoController

    private val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val nuevoSaldo = result.data?.getIntExtra("nuevo_total", 0) ?: 0
                binding.txtSaldo.text = "$nuevoSaldo"
                SaldoModel.saldo = nuevoSaldo
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = HomeActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        model = DepositoModel()

        actualizarInterfaz()

        binding.btnIngresarDinero.setOnClickListener {
            val intent = Intent(this, IngresarActivity::class.java)
            startForResult.launch(intent)
        }

        binding.btnEnviarDinero.setOnClickListener {
            val intent = Intent(this, EnviarActivity::class.java)
            startForResult.launch(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        binding.txtNombre.text = UsuarioModel.showUser()
        actualizarInterfaz()
    }

    fun actualizarInterfaz() {
        val saldoActual = SaldoModel.showSaldo()
        binding.txtSaldo.text = "$saldoActual"
    }
}