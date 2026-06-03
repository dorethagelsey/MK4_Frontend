package com.example.go_capai

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // 1. ENDPOINT AUTHENTICATION
    @POST("auth/register") // <-- "api/" didepan sudah dihapus
    fun register(@Body data: Map<String, String>): Call<Any>

    @POST("auth/login")
    fun login(@Body request: Map<String, String>): Call<Any>


    // 2. ENDPOINT SAVINGS GOALS (Protected)
    @GET("savings-goals")
    fun getSavingsGoals(): Call<Any>

    @GET("savings-goals/{id}")
    fun getDetailGoal(@Path("id") goalId: String): Call<Any>

    @POST("savings-goals")
    fun createGoal(@Body request: Map<String, Any>): Call<Any>


    // 3. ENDPOINT TRANSACTIONS (Protected)
    @GET("savings-transactions")
    fun getAllTransactions(): Call<Any>

    @GET("savings-goals/{goalId}/transactions")
    fun getTransactionsByGoal(@Path("goalId") goalId: String): Call<Any>
}