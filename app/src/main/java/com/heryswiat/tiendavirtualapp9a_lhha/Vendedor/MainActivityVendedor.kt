package com.heryswiat.tiendavirtualapp9a_lhha.Vendedor

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth
import com.heryswiat.tiendavirtualapp9a_lhha.LoginVendedorActivity
import com.heryswiat.tiendavirtualapp9a_lhha.R
import com.heryswiat.tiendavirtualapp9a_lhha.Vendedor.Bottom_Nav_Fragments_Vendedor.FragmentMisProductosV
import com.heryswiat.tiendavirtualapp9a_lhha.Vendedor.Bottom_Nav_Fragments_Vendedor.FragmentOrdenesV
import com.heryswiat.tiendavirtualapp9a_lhha.Vendedor.Nav_Fragments_Vendedor.FragmentInicioV
import com.heryswiat.tiendavirtualapp9a_lhha.Vendedor.Nav_Fragments_Vendedor.FragmentMiTiendaV
import com.heryswiat.tiendavirtualapp9a_lhha.Vendedor.Nav_Fragments_Vendedor.FragmentReseniasV
import com.heryswiat.tiendavirtualapp9a_lhha.databinding.ActivityMainBinding
import com.heryswiat.tiendavirtualapp9a_lhha.databinding.ActivityMainVendedorBinding

class MainActivityVendedor : AppCompatActivity() , NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainVendedorBinding
    private var firebaseAuth : FirebaseAuth ? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainVendedorBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val toolbar = findViewById<Toolbar>(R.id.toolBar)
        setSupportActionBar(toolbar)

        firebaseAuth = FirebaseAuth.getInstance()
        comprobarSesion()

        binding.navigationView.setNavigationItemSelectedListener(this)

        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            toolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        replaceFragment(FragmentInicioV())
        binding.navigationView.setCheckedItem(R.id.op_inicio_v)

    }

    private fun cerrarSesion() {
        firebaseAuth!!.signOut()
        startActivity(Intent(applicationContext, LoginVendedorActivity::class.java ))
        finish()
        Toast.makeText(applicationContext, "Has cerrado sesion de vendedor", Toast.LENGTH_SHORT).show()
    }

    private fun comprobarSesion() {
        if (firebaseAuth!!.currentUser == null) {
            /* Si el usuario no ha iniciado sessión, que lo dirija a la opcion de login  */
            startActivity(Intent(applicationContext, LoginVendedorActivity :: class.java))
            Toast.makeText(applicationContext, "Vendedor no registrado o no logueado", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(applicationContext, "Vendedor en linea", Toast.LENGTH_SHORT).show()
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.navFragment, fragment)
            .commit()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.op_inicio_v->{
                replaceFragment(FragmentInicioV())
            }
            R.id.op_mi_tienda_v->{
                replaceFragment(FragmentMiTiendaV())
            }
            R.id.op_resenia_v->{
                replaceFragment(FragmentReseniasV())
            }
            R.id.op_cerrar_session_v->{
                //Toast.makeText(applicationContext, "Saliste de la aplicación", Toast.LENGTH_SHORT).show()
                cerrarSesion()
            }
            R.id.op_mis_productos_v->{
                replaceFragment(FragmentMisProductosV())
            }
            R.id.op_mis_ordenes_v->{
                replaceFragment(FragmentOrdenesV())
            }
        }
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
}

/***
 * En kotlin, el doble signo de exclamación !!, se utiliza para realizar un "asert not null"
 * (afirmación de no nulo). Y significa que esta asegurando al compilador que la variable
 * a la que te refieres no es nula, incluso si el compilador no puede inferirlo por si mismo.
 * Si la variable es nula en tiempo de ejecución, se lanzara una excepción (NullPointerException).
 * Lo podemos atrapar con una variable e->
 * */