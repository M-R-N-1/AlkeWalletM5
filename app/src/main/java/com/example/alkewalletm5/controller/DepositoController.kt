package com.example.alkewalletm5.controller

import com.example.alkewalletm5.model.Deposito
import com.example.alkewalletm5.model.DepositoModel

class DepositoController {
    private val model: DepositoModel = DepositoModel()

    fun saveDeposito(amount: Int): Boolean {
        return model.saveDeposito(amount)
    }

    fun saveRetiro(amount: Int): Boolean {
        return model.saveRetiro(amount)
    }

    fun obtenerSaldoActual(): Int {
        return model.saldoActual
    }
}