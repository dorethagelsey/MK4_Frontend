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

class CreateAccountActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_create_account)

        // 1. Inisialisasi komponen UI dari XML (Termasuk ID EditText baru yang kita tambahkan tadi)
        val edtNama = findViewById<EditText>(R.id.edtNamaCreate)
        val edtEmail = findViewById<EditText>(R.id.edtEmailCreate)
        val edtPassword = findViewById<EditText>(R.id.edtPasswordCreate)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPasswordCreate)

        val btnDaftar = findViewById<Button>(R.id.btnDaftarCreate)
        val btnGoogle = findViewById<Button>(R.id.btnGoogleCreate)
        val txtMasuk = findViewById<TextView>(R.id.txtMasukSekarang)
        val txtTerms = findViewById<TextView>(R.id.txtTerms)

        // 2. Hubungkan ApiService lewat ApiClient (Pastikan IP laptop Anda sudah benar di ApiClient.kt)
        val apiService = ApiClient.instance.create(ApiService::class.java)

        // 3. Aksi ketika tombol "Daftar" diklik
        btnDaftar.setOnClickListener {
            val name = edtNama.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString().trim()
            val confirmPassword = edtConfirmPassword.text.toString().trim()

            // Validasi input kosong
            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi panjang password minimum 8 karakter (sesuai hint XML)
            if (password.length < 8) {
                Toast.makeText(this, "Kata sandi minimal harus 8 karakter!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi kecocokan password dengan konfirmasinya
            if (password != confirmPassword) {
                Toast.makeText(this, "Kata sandi dan konfirmasi tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Bungkus data register ke dalam Map untuk body request POST ke Laravel
            val registerData = mapOf(
                "name" to name,
                "email" to email,
                "password" to password
            )

            // Tembak API register ke Laravel backend
            apiService.register(registerData).enqueue(object : Callback<Any> {
                override fun onResponse(call: Call<Any>, response: Response<Any>) {
                    if (response.isSuccessful) {
                        EditProfileActivity.userName = name
                        EditProfileActivity.userEmail = email
                        Toast.makeText(this@CreateAccountActivity, "Registrasi Berhasil! Silakan Login.", Toast.LENGTH_LONG).show()

                        // Setelah sukses, arahkan user kembali ke halaman Login
                        val intent = Intent(this@CreateAccountActivity, LoginActivity::class.java)
                        startActivity(intent)
                        finish() // Menutup activity agar tidak bisa di-back
                    } else {
                        // 1. Ambil pesan atau kode error asli dari Laravel backend
                        val errorCode = response.code() // contoh: 422 atau 500
                        val errorBody = response.errorBody()?.string() // detail teks JSON errornya

                        // 2. Tampilkan pesan gabungan agar kita tahu penyebab aslinya
                        Toast.makeText(
                            this@CreateAccountActivity,
                            "Gagal (Code: $errorCode)! Periksa Logcat/DB.",
                            Toast.LENGTH_LONG
                        ).show()

                        // 3. Cetak ke Logcat Android Studio dengan Tag: API_RESPONSE_ERROR
                        android.util.Log.e("API_RESPONSE_ERROR", "Status Code: $errorCode | Body: $errorBody")
                    }
                }

                override fun onFailure(call: Call<Any>, t: Throwable) {
                    // Jika jaringan terputus atau server laravel di laptop mati
                    Toast.makeText(this@CreateAccountActivity, "Gagal terhubung ke server: ${t.message}", Toast.LENGTH_LONG).show()
                }
            })

        // 4. Navigasi standar bawaan Anda (Tetap Dipertahankan)
        btnGoogle.setOnClickListener {
            // Bisa disesuaikan nanti untuk integrasi Google Sign-In
            startActivity(Intent(this, LoginActivity::class.java))
        }

        txtMasuk.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        txtTerms.setOnClickListener {
            startActivity(Intent(this, TermsActivity::class.java))
        }
    }
}}