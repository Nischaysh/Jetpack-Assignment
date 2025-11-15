package com.example.assignment

import androidx.lifecycle.ViewModel
import io.reactivex.rxjava3.disposables.CompositeDisposable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(private val repo: ProductRepository) : ViewModel() {

    private val disposable = CompositeDisposable()

    private val _mens = MutableStateFlow<List<Product>>(emptyList())
    val mens = _mens.asStateFlow()

    private val _electronics = MutableStateFlow<List<Product>>(emptyList())
    val electronics = _electronics.asStateFlow()

    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun loadData() {
        _loading.value = true

        val d = repo.getCategories()
            .subscribe({ pair ->
                _mens.value = pair.first
                _electronics.value = pair.second
                _loading.value = false
            }, {
                _error.value = it.message
                _loading.value = false
            })

        disposable.add(d)
    }

    override fun onCleared() {
        disposable.clear()
    }
}
