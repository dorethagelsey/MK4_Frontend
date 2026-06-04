package com.example.go_capai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {

    companion object {
        var userName = ""
        var userEmail = ""
        var userPhone = ""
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

            userName = edtName.text.toString().trim()
            userEmail = edtEmail.text.toString().trim()
            userPhone = edtPhone.text.toString().trim()

            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
}