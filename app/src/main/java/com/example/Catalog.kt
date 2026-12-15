// Catalog.kt
// Logika murni Kotlin (tanpa ketergantungan Android) untuk mencari, memfilter, dan mengurutkan produk.
package com.example

/** Pilihan mode pengurutan daftar produk di katalog. */
enum class SortMode(val label: String) {
    DEFAULT("Urutan awal"),
    CHEAPEST("Harga terendah"),
    PRICIEST("Harga tertinggi"),
    NAME("Nama A–Z")
}

/**
 * Menyaring dan mengurutkan daftar produk secara bersamaan.
 * Nilai category = null berarti menampilkan semua kategori.
 */
fun filterProducts(
    catalog: List<Product>,
    category: Category?,
    keyword: String,
    sort: SortMode
): List<Product> {
    val cleanKeyword = keyword.trim()
    val filtered = catalog.filter { product ->
        val matchesCategory = category == null || product.category == category
        val matchesKeyword = cleanKeyword.isEmpty() ||
            product.name.contains(cleanKeyword, ignoreCase = true)
        matchesCategory && matchesKeyword
    }
    return when (sort) {
        SortMode.DEFAULT -> filtered
        SortMode.CHEAPEST -> filtered.sortedBy { it.price }
        SortMode.PRICIEST -> filtered.sortedByDescending { it.price }
        SortMode.NAME -> filtered.sortedBy { it.name.lowercase() }
    }
}
