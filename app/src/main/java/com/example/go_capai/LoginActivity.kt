package com.example.go_capai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_login)

        // 1. Inisialisasi komponen UI dari activity_login.xml
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val txtDaftar = findViewById<TextView>(R.id.txtDaftar)

        // 2. Hubungkan ApiService lewat ApiClient (Pastikan IP di ApiClient.kt sudah http://192.168.1.8:8000/)
        val apiService = ApiClient.instance.create(ApiService::class.java)

        // 3. Aksi ketika tombol "Masuk" diklik
        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            // Validasi input sederhana agar tidak mengirimkan teks kosong
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Bungkus data email & password dalam bentuk Map untuk dikirim ke body request POST
            val loginData = mapOf(
                "email" to email,
                "password" to password
            )

            // Tembak API login ke Laravel
            apiService.login(loginData).enqueue(object : Callback<Any> {
                override fun onResponse(call: Call<Any>, response: Response<Any>) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@LoginActivity, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                        // Pindah ke halaman Home Dashboard setelah sukses masuk
                        val intent = Intent(this@LoginActivity, HomeDashboardActivity::class.java)
                        startActivity(intent)
                        finish() // Tutup LoginActivity agar user tidak bisa klik tombol 'Back' kembali ke sini
                    } else {
                        // Jika server merespon error (misal kode 401 karena password/email salah di database)
                        Toast.makeText(this@LoginActivity, "Login Gagal: Email atau Password salah", Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<Any>, t: Throwable) {
                    // Jika jaringan putus atau server laravel mati
                    Toast.makeText(this@LoginActivity, "Gagal konek ke server: ${t.message}", Toast.LENGTH_LONG).show()
                }
            })
        }

        // 4. Aksi ketika teks "Daftar" diklik
        txtDaftar.setOnClickListener {
            startActivity(Intent(this, CreateAccountActivity::class.java))
        }
    }
}