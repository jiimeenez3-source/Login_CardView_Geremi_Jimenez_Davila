package com.example.pena_madridista

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pena_madridista.databinding.ActivityLoginBinding

// Usuario y contraseña correctos
private const val MYUSER = "geremi"
private const val MYPASS = "1234"

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.ajustarBordes()

        binding.botonValidar.setOnClickListener {
            val usuario = binding.editUsuario.text.toString().trim()
            val password = binding.editPassword.text.toString()

            if (usuario == MYUSER && password == MYPASS) {
                // Intent explícito al Activity principal, pasando usuario y contraseña
                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra("EXTRA_USUARIO", usuario)
                    putExtra("EXTRA_PASSWORD", password)
                }
                startActivity(intent)
                finish() // para que el botón Atrás no vuelva al Login
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
