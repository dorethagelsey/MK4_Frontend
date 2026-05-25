package com.example.go_capai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    companion object {
        var userName = "Bintang Naba"
        var userEmail = "bintang.naba@example.com"
        var userPhone = "+62 812 3456 7890"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_edit_profile)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPhone = findViewById<EditText>(R.id.edtPhone)
        val btnSave = findViewById<Button>(R.id.btnSave)

        edtName.setText(userName)
        edtEmail.setText(userEmail)
        edtPhone.setText(userPhone)

        btnBack.setOnClickListener {
            finish()
        }

        btnSave.setOnClickListener {

            userName = edtName.text.toString()
            userEmail = edtEmail.text.toString()
            userPhone = edtPhone.text.toString()

            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}