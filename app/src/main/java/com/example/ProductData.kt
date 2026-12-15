// ProductData.kt
// Daftar 8 produk contoh khas Lampung dalam 3 kategori.
package com.example

/** Katalog awal berisi kopi, camilan, dan peralatan seduh khas Lampung. */
val products: List<Product> = listOf(
    Product(
        id = "k01",
        name = "Robusta Sangrai Biji 250 g",
        category = Category.KOPI,
        price = 48000,
        emoji = "☕",
        description = "Biji robusta sangrai medium dari kebun rakyat Lampung dengan aroma cokelat dan rempah yang pas untuk seduhan tubruk."
    ),
    Product(
        id = "k02",
        name = "Robusta Bubuk Halus 250 g",
        category = Category.KOPI,
        price = 45000,
        emoji = "🫘",
        description = "Kopi robusta giling halus siap seduh dengan karakter rasa pekat dan sentuhan manis karamel alami."
    ),
    Product(
        id = "k03",
        name = "Kopi Gula Aren Sachet (isi 10)",
        category = Category.KOPI,
        price = 32000,
        emoji = "🧋",
        description = "Perpaduan praktis kopi robusta Lampung dan gula aren asli yang nikmat diseduh panas maupun dingin."
    ),
    Product(
        id = "c01",
        name = "Keripik Pisang Cokelat 200 g",
        category = Category.CAMILAN,
        price = 22000,
        emoji = "🍌",
        description = "Irisan pisang kepok renyah khas Lampung berbalut cokelat manis legit sebagai teman setia minum kopi."
    ),
    Product(
        id = "c02",
        name = "Kemplang Panggang 150 g",
        category = Category.CAMILAN,
        price = 18000,
        emoji = "🍘",
        description = "Kerupuk ikan tenggiri panggang yang gurih, renyah, dan diolah tanpa pengawet langsung dari pesisir Lampung."
    ),
    Product(
        id = "c03",
        name = "Keripik Tempe Pedas 180 g",
        category = Category.CAMILAN,
        price = 20000,
        emoji = "🌶️",
        description = "Tempe tipis garing dengan balutan bumbu cabai dan daun jeruk yang menghadirkan sensasi pedas gurih."
    ),
    Product(
        id = "a01",
        name = "Gelas Keramik Bukit",
        category = Category.PERALATAN,
        price = 35000,
        emoji = "🍵",
        description = "Cangkir keramik tebal berkapasitas 250 ml dengan motif perbukitan untuk menjaga kehangatan kopi lebih lama."
    ),
    Product(
        id = "a02",
        name = "Saringan Kopi Tubruk",
        category = Category.PERALATAN,
        price = 28000,
        emoji = "🥄",
        description = "Saringan kopi berbahan baja tahan karat berpori halus agar seduhan lebih bersih, mudah dicuci, dan awet."
    )
)
