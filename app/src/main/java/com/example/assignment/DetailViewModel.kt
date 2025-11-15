package com.example.assignment

import androidx.lifecycle.ViewModel
import io.reactivex.rxjava3.disposables.CompositeDisposable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailViewModel(private val repo: ProductRepository) : ViewModel() {

    private val disposable = CompositeDisposable()

    private val _product = MutableStateFlow<Product?>(null)
    val product = _product.asStateFlow()

    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    fun load(id: Int) {
        val d = repo.getProductById(id)
            .subscribe({
                _product.value = it
                _loading.value = false
            }, {
                _loading.value = false
            })

        disposable.add(d)
    }

    override fun onCleared() {
        disposable.clear()
    }
}
