package com.example.pena_madridista

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pena_madridista.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.ajustarBordes()

        // Datos recibidos desde el Login
        val usuario = intent.getStringExtra("EXTRA_USUARIO") ?: ""
        val password = intent.getStringExtra("EXTRA_PASSWORD") ?: ""
        binding.textUsuario.text = "Usuario: $usuario"
        binding.textPassword.text = "Contraseña: $password"

        // Dos CardView de ejemplo; el mismo diseño servirá para los elementos de la lista
        binding.cardQuedada.imagenIcono.setImageResource(R.drawable.ic_calendario)
        binding.cardQuedada.textTitulo.text = "Quedada para ver el partido"
        binding.cardQuedada.textDescripcion.text = "Sábado a las 21:00 en la sede de la peña"

        binding.cardViaje.imagenIcono.setImageResource(R.drawable.ic_autobus)
        binding.cardViaje.textTitulo.text = "Viaje al Santiago Bernabéu"
        binding.cardViaje.textDescripcion.text = "Salida en autobús a las 08:00 desde la sede"
    }
}
