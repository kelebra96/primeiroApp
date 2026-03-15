package com.example.primeiroapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class NomesActivity : AppCompatActivity() {

    private lateinit var btnVoltar: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nomes)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        btnVoltar = findViewById(R.id.btnVoltar)
        btnLogout = findViewById(R.id.btnLogout)
    }

    private fun setupListeners() {
        // Botão para voltar para tela principal
        btnVoltar.setOnClickListener {
            finish()
        }

        // Botão para fazer logout e voltar para tela de login
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
