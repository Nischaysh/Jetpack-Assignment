package com.example.assignment


import io.reactivex.rxjava3.core.Single

class ProductRepository(private val api: ApiService) {

    fun getCategories(): Single<Pair<List<Product>, List<Product>>> {
        return Single.zip(
            api.getMensClothing(),
            api.getElectronics()
        ) { mens, electronics ->
            Pair(mens, electronics)
        }
    }

    fun getProductById(id: Int): Single<Product> {
        return api.getProductById(id)
    }
}
