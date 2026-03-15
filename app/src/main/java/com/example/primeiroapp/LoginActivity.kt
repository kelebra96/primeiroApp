package com.example.primeiroapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var editEmail: TextInputEditText
    private lateinit var editPassword: TextInputEditText
    private lateinit var btnLogin: Button

    companion object {
        private const val VALID_EMAIL = "admin@teste.com"
        private const val VALID_PASSWORD = "teste123"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        editEmail = findViewById(R.id.editEmail)
        editPassword = findViewById(R.id.editPassword)
        btnLogin = findViewById(R.id.btnLogin)
    }

    private fun setupListeners() {
        btnLogin.setOnClickListener {
            validateLogin()
        }
    }

    private fun validateLogin() {
        val email = editEmail.text.toString().trim()
        val password = editPassword.text.toString()

        if (email == VALID_EMAIL && password == VALID_PASSWORD) {
            // Login correto - ir para tela principal
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            // Login incorreto - mostrar Toast de erro
            Toast.makeText(this, R.string.error_login, Toast.LENGTH_SHORT).show()
        }
    }
}
