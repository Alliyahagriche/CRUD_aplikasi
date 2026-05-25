package com.example.crud_data.php

import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("read_api.php")
    fun getUsers(): Call<List<User>>

    @FormUrlEncoded
    @POST("insert.php")
    fun createUser(
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Call<MsgResponse>

    @FormUrlEncoded
    @POST("update.php")
    fun updateUser(
        @Field("id") id: Int,
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Call<MsgResponse>

    @FormUrlEncoded
    @POST("delete.php")
    fun deleteUser(
        @Field("id") id: Int
    ): Call<MsgResponse>

    @FormUrlEncoded
    @POST("read_api.php")
    fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): Call<List<User>>
}