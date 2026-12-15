// Product.kt
// Model data produk dan daftar kategori toko Kopi Bukit.
package com.example

/** Kategori produk yang juga digunakan pada chip filter di beranda. */
enum class Category(val label: String) {
    KOPI("Kopi"),
    CAMILAN("Camilan"),
    PERALATAN("Peralatan")
}

/**
 * Representasi satu produk di katalog.
 * Harga memakai tipe Int (Rupiah utuh) untuk menghindari galat pembulatan.
 */
data class Product(
    val id: String,
    val name: String,
    val category: Category,
    val price: Int,
    val description: String,
    val emoji: String
)
