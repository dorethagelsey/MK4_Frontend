package com.example.go_capai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val txtDaftar = findViewById<TextView>(R.id.txtDaftar)

        btnLogin.setOnClickListener {
            startActivity(Intent(this, HomeDashboardActivity::class.java))
        }

        txtDaftar.setOnClickListener {
            startActivity(Intent(this, CreateAccountActivity::class.java))
        }
    }
}