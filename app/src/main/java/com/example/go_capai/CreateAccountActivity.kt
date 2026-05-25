package com.example.go_capai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CreateAccountActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_create_account)

        val btnDaftar = findViewById<Button>(R.id.btnDaftarCreate)
        val btnGoogle = findViewById<Button>(R.id.btnGoogleCreate)
        val txtMasuk = findViewById<TextView>(R.id.txtMasukSekarang)

        btnDaftar.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnGoogle.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        txtMasuk.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        val txtTerms = findViewById<TextView>(R.id.txtTerms)

        txtTerms.setOnClickListener {
            startActivity(Intent(this, TermsActivity::class.java))
        }
    }
}