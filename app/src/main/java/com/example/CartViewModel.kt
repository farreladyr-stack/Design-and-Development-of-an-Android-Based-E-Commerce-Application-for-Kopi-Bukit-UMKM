// CartViewModel.kt
// Mengelola state keranjang belanja secara reaktif dan menyimpannya ke SharedPreferences.
package com.example

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel keranjang belanja.
 * Memanfaatkan StateFlow agar bertahan saat layar diputar dan SharedPreferences
 * agar isi keranjang tetap tersimpan setelah aplikasi ditutup.
 */
class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _cart = MutableStateFlow(
        Cart.decode(prefs.getString(KEY_CART, "") ?: "")
    )

    /** Aliran state keranjang saat ini untuk diamati oleh UI Compose. */
    val cart: StateFlow<Cart> = _cart.asStateFlow()

    /** Menambah 1 unit produk ke keranjang dan mengembalikan true jika berhasil ditambah. */
    fun add(product: Product): Boolean {
        val current = _cart.value
        if (current.quantityOf(product.id) >= Cart.MAX_QUANTITY) {
            return false
        }
        update(current.add(product))
        return true
    }

    /** Mengurangi 1 unit produk; otomatis menghapus produk saat jumlah mencapai nol. */
    fun decrease(id: String) {
        update(_cart.value.decrease(id))
    }

    /** Menghapus produk tertentu secara langsung dari keranjang. */
    fun remove(id: String) {
        update(_cart.value.remove(id))
    }

    /** Mengosongkan seluruh isi keranjang. */
    fun clear() {
        update(_cart.value.clear())
    }

    private fun update(newCart: Cart) {
        _cart.value = newCart
        prefs.edit().putString(KEY_CART, newCart.encode()).apply()
    }

    private companion object {
        const val PREFS_NAME = "kopi_bukit"
        const val KEY_CART = "cart"
    }
}
