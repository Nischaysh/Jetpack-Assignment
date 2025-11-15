package com.example.assignment

import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("products/category/men's clothing")
    fun getMensClothing(): Single<List<Product>>

    @GET("products/category/electronics")
    fun getElectronics(): Single<List<Product>>

    @GET("products/{id}")
    fun getProductById(@Path("id") id: Int): Single<Product>
}
