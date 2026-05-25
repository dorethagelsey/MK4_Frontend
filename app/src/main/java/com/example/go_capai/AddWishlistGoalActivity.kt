package com.example.go_capai

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class AddWishlistGoalActivity : AppCompatActivity() {

    private lateinit var imgGoal: ImageView

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                imgGoal.setImageURI(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_add_wishlist_goal)

        val btnBack = findViewById<ImageView>(R.id.btnBackWishlist)
        val btnCreate = findViewById<AppCompatButton>(R.id.btnCreateGoal)
        imgGoal = findViewById(R.id.imgGoal)

        // OPEN GALLERY
        imgGoal.setOnClickListener {
            pickImage.launch("image/*")
        }

        // BACK
        btnBack.setOnClickListener {
            finish()
        }

        // SAVE GOAL
        btnCreate.setOnClickListener {
            Toast.makeText(this, "Goal berhasil disimpan", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, WishlistActivity::class.java))
            finish()
        }
    }
}