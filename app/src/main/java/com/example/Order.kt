// Order.kt
// Logika murni Kotlin untuk format Rupiah, validasi form pemesan, serta pembuatan pesan dan tautan WhatsApp.
package com.example

import java.net.URLEncoder
import kotlin.math.abs

/** Mengubah angka bulat menjadi format mata uang Rupiah, misalnya 48000 -> "Rp48.000". */
fun formatRupiah(amount: Int): String {
    val digits = abs(amount).toString()
    val formatted = StringBuilder()
    for (i in digits.indices) {
        if (i > 0 && (digits.length - i) % 3 == 0) {
            formatted.append('.')
        }
        formatted.append(digits[i])
    }
    val prefix = if (amount < 0) "-Rp" else "Rp"
    return prefix + formatted.toString()
}

/**
 * Memvalidasi nama penerima pesanan.
 * Mengembalikan teks pesan kesalahan jika tidak valid, atau null jika sudah benar.
 */
fun validateName(value: String): String? {
    val trimmed = value.trim()
    if (trimmed.isEmpty()) return "Nama wajib diisi"
    if (trimmed.length < 3) return "Nama minimal 3 karakter"
    return null
}

/**
 * Memvalidasi alamat pengiriman lengkap.
 * Mengembalikan teks pesan kesalahan jika tidak valid, atau null jika sudah benar.
 */
fun validateAddress(value: String): String? {
    val trimmed = value.trim()
    if (trimmed.isEmpty()) return "Alamat wajib diisi"
    if (trimmed.length < 10) return "Alamat terlalu singkat (minimal 10 karakter)"
    return null
}

/**
 * Menyusun pesan pesanan otomatis untuk dikirim ke WhatsApp toko.
 * Memuat nama toko, daftar produk bernomor, jumlah, subtotal per item, total, nama, dan alamat.
 */
fun buildOrderMessage(lines: List<CartLine>, name: String, address: String): String {
    val totalPayment = lines.sumOf { it.subtotal }
    return buildString {
        append("Halo $STORE_NAME, saya ingin memesan:\n\n")
        lines.forEachIndexed { index, line ->
            append("${index + 1}. ${line.product.name} x${line.quantity} = ${formatRupiah(line.subtotal)}\n")
        }
        append("\nTotal: ${formatRupiah(totalPayment)}\n\n")
        append("Nama: ${name.trim()}\n")
        append("Alamat: ${address.trim()}")
    }
}

/**
 * Membuat URL tautan https://wa.me/ yang aman untuk Intent ACTION_VIEW.
 * Spasi hasil URLEncoder ("+") diubah menjadi "%20" agar terbaca rapi di semua aplikasi.
 */
fun buildWhatsAppUrl(message: String): String {
    val encoded = URLEncoder.encode(message, "UTF-8").replace("+", "%20")
    return "https://wa.me/$WHATSAPP_NUMBER?text=$encoded"
}
