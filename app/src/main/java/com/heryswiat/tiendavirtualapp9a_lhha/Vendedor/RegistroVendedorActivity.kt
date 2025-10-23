package com.heryswiat.tiendavirtualapp9a_lhha.Vendedor

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.heryswiat.tiendavirtualapp9a_lhha.Constantes
import com.heryswiat.tiendavirtualapp9a_lhha.R
import com.heryswiat.tiendavirtualapp9a_lhha.databinding.ActivityRegistroVendedorBinding

class RegistroVendedorActivity : AppCompatActivity() {

    private lateinit var binding : ActivityRegistroVendedorBinding
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var progressDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegistroVendedorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Esperar  por favor")
        progressDialog.setCanceledOnTouchOutside(false)

        binding.btnRegistrarV.setOnClickListener {
            validarInformacion()
        }
    }

    private var nombres = ""
    private var email = ""
    private var password = ""
    private var cpassword = ""
    private fun validarInformacion() {
        nombres = binding.etNombresV.text.toString().trim()
        email = binding.etEmailV.text.toString().trim()
        password = binding.etPasswordV.text.toString().trim()
        cpassword = binding.etCPasswordV.text.toString().trim()

        if (nombres.isEmpty()) {
            binding.etNombresV.error = "Ingrese su nombre completo"
            binding.etNombresV.requestFocus()
        } else if (email.isEmpty()) {
            binding.etEmailV.error = "Ingrese su email"
            binding.etEmailV.requestFocus()
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmailV.error = "Email no valido"
            binding.etEmailV.requestFocus()
        } else if (password.isEmpty()) {
            binding.etPasswordV.error = "Ingrese su contraseña"
            binding.etPasswordV.requestFocus()
        } else if (password.length < 6 ) {
            binding.etPasswordV.error = "Nesecita 6 o más caracteres"
            binding.etPasswordV.requestFocus()
        } else if (cpassword.isEmpty()) {
            binding.etCPasswordV.error = "Confirme su cotraseña"
            binding.etCPasswordV.requestFocus()
        } else if (password != cpassword) {
            binding.etCPasswordV.error = "No coincide su verificacion de contraseña"
            binding.etCPasswordV.requestFocus()
        } else {
            registrarVendedor()
        }
    }

    private fun registrarVendedor() {
        progressDialog.setMessage("Creando cuenta")
        progressDialog.show()

        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                insertarInforDB()
            }
            .addOnFailureListener {
                e->
                Toast.makeText(this, "Falló el registro debido a ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun insertarInforDB() {
        progressDialog.setMessage("Guardando información en la base de datos: Usuarios")

        val uidBD = firebaseAuth.uid
        val nombreDB = nombres
        val emailDB = email

        val tiempoDB = Constantes().obtenerTiempoD()

        val datosVendedor = HashMap<String, Any>()

        datosVendedor["uid"] = "$uidBD"
        datosVendedor["nombres"] = "$nombreDB"
        datosVendedor["email"] = "$emailDB"
        datosVendedor["tipoUsuario"] = "vendedor"
        datosVendedor["tiempo_registro"] = tiempoDB

        // Insertar los datos en la DB de firebase
        val references = FirebaseDatabase.getInstance().getReference("Usuarios")
        references.child(uidBD!!)
            .setValue(datosVendedor)
            .addOnSuccessListener {
                progressDialog.dismiss() // ocultar el progresDialog de la linea 90
                startActivity(Intent(this, MainActivityVendedor::class.java))
                finish() // Terminar o vaciar la pila
            }

            .addOnFailureListener {
                    e->
                progressDialog.dismiss() // ocultar el progresDialog de la linea 90
                Toast.makeText(this, "Fallo el registro en la Base de Datos debido a: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}

/*
* Cliente
* Vamos a crear:
* 1. Navigation Drawer
* 2. Button Navigation Bar
* */