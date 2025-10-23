package com.heryswiat.tiendavirtualapp9a_lhha.Cliente

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.heryswiat.tiendavirtualapp9a_lhha.R
import com.heryswiat.tiendavirtualapp9a_lhha.databinding.ActivityMainClienteBinding

class MainActivityCliente : AppCompatActivity() {

    private lateinit var binding : ActivityMainClienteBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_cliente)

    }
}