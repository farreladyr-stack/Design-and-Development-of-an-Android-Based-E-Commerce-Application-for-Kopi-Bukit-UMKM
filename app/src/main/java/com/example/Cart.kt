// Cart.kt
// Logika keranjang belanja murni Kotlin (immutable) tanpa ketergantungan Android.
package com.example

/** Satu baris item di dalam keranjang belanja beserta jumlah dan subtotalnya. */
data class CartLine(
    val product: Product,
    val quantity: Int
) {
    /** Subtotal harga untuk item ini dalam Rupiah utuh. */
    val subtotal: Int
        get() = product.price * quantity
}

/**
 * Representasi keranjang yang bersifat tidak dapat diubah (immutable).
 * Setiap aksi tambah, kurang, atau hapus menghasilkan instance Cart baru
 * sehingga perubahan state mudah dideteksi oleh Jetpack Compose.
 */
class Cart private constructor(private val items: Map<String, Int>) {

    companion object {
        /** Batas maksimal jumlah per produk agar pesanan tetap terkendali. */
        const val MAX_QUANTITY = 99

        /** Instance keranjang kosong bawaan. */
        val EMPTY = Cart(emptyMap())

        /**
         * Mengubah teks berseri "id:jumlah,id:jumlah" kembali menjadi objek Cart.
         * Data yang rusak atau di luar rentang valid diabaikan dengan aman.
         */
        fun decode(source: String): Cart {
            if (source.isBlank()) return EMPTY
            val parsed = LinkedHashMap<String, Int>()
            for (entry in source.split(",")) {
                val parts = entry.split(":")
                if (parts.size != 2) continue
                val id = parts[0].trim()
                val qty = parts[1].trim().toIntOrNull() ?: continue
                if (id.isNotEmpty() && qty in 1..MAX_QUANTITY) {
                    parsed[id] = qty
                }
            }
            return if (parsed.isEmpty()) EMPTY else Cart(parsed)
        }
    }

    /** Bernilai true apabila keranjang tidak memiliki produk sama sekali. */
    val isEmpty: Boolean
        get() = items.isEmpty()

    /** Total seluruh unit barang yang ada di keranjang. */
    val totalQuantity: Int
        get() = items.values.sum()

    /** Mengambil jumlah item tertentu di keranjang, atau 0 jika belum dipilih. */
    fun quantityOf(id: String): Int = items[id] ?: 0

    /** Menambah 1 unit produk hingga batas maksimal MAX_QUANTITY (99). */
    fun add(product: Product): Cart {
        val current = quantityOf(product.id)
        if (current >= MAX_QUANTITY) return this
        return Cart(items + (product.id to current + 1))
    }

    /** Mengurangi 1 unit produk, atau menghapusnya jika jumlah mencapai nol. */
    fun decrease(id: String): Cart {
        val current = quantityOf(id)
        if (current <= 0) return this
        return if (current == 1) {
            Cart(items - id)
        } else {
            Cart(items + (id to current - 1))
        }
    }

    /** Menghapus produk tertentu secara langsung dari keranjang. */
    fun remove(id: String): Cart {
        if (id !in items) return this
        return Cart(items - id)
    }

    /** Mengosongkan seluruh isi keranjang. */
    fun clear(): Cart = EMPTY

    /** Mengubah isi peta keranjang menjadi daftar CartLine sesuai urutan katalog. */
    fun lines(catalog: List<Product>): List<CartLine> =
        catalog.mapNotNull { product ->
            val qty = quantityOf(product.id)
            if (qty > 0) CartLine(product = product, quantity = qty) else null
        }

    /** Menghitung total keseluruhan pembayaran seluruh item di keranjang. */
    fun total(catalog: List<Product>): Int =
        lines(catalog).sumOf { it.subtotal }

    /** Mengubah isi keranjang menjadi teks ringkas untuk disimpan di SharedPreferences. */
    fun encode(): String =
        items.entries.joinToString(",") { "${it.key}:${it.value}" }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Cart) return false
        return items == other.items
    }

    override fun hashCode(): Int = items.hashCode()
}
