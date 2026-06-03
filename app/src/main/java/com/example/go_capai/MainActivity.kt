package com.example.go_capai

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast // Ditambahkan untuk memunculkan notifikasi di HP
import androidx.viewpager2.widget.ViewPager2
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        val viewPager = findViewById<ViewPager2>(R.id.viewPagerOnboarding)

        val adapter = OnboardingAdapter()
        viewPager.adapter = adapter

        // ========================================================
        // KODE YANG SUDAH DIPERBAIKI SESUAI ENDPOINT LARAVEL
        // ========================================================

        // 1. Inisialisasi ApiService lewat ApiClient (Pastikan IP di ApiClient.kt sudah http://192.168.1.8:8000/)
        val apiService = ApiClient.instance.create(ApiService::class.java)

        // 2. Mengubah pemanggilan dari getUsers() menjadi getSavingsGoals() sesuai plan backend Anda
        apiService.getSavingsGoals().enqueue(object : Callback<Any> {

            // Fungsi ini jalan kalau aplikasi sukses terhubung ke server laptop Anda
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val dataGoal = response.body()
                    // Memunculkan data goal jika berhasil
                    Toast.makeText(this@MainActivity, "Koneksi Sukses! Data Goal: $dataGoal", Toast.LENGTH_LONG).show()
                } else {
                    // Jika muncul respons kode 401 (Unauthorized), itu tandanya koneksi sudah BERHASIL tembus ke Laravel,
                    // tetapi rutenya terkunci karena butuh token login (Authentication Sanctum).
                    Toast.makeText(this@MainActivity, "Respon Server Laravel: Kode ${response.code()}", Toast.LENGTH_LONG).show()
                }
            }

            // Fungsi ini jalan kalau gagal total (misal salah ketik IP, server mati, atau beda Wi-Fi)
            override fun onFailure(call: Call<Any>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Gagal Total Konek: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
        // ========================================================
    }
}