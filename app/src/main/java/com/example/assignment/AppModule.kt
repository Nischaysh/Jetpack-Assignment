package com.example.assignment


import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { RetrofitClient.create() }

    single { ProductRepository(get()) }

    viewModel { HomeViewModel(get()) }
    viewModel { DetailViewModel(get()) }
}
