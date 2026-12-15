// AppLogicTest.kt
// Pengujian unit (JVM) untuk seluruh logika murni Kopi Bukit tanpa memerlukan emulator.
package com.example

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppLogicTest {

    private val kopi = products.first { it.id == "k01" }      // Rp48.000
    private val kemplang = products.first { it.id == "c02" }  // Rp18.000
    private val gelas = products.first { it.id == "a01" }     // Rp35.000

    @Test
    fun keranjangKosongMemilikiNilaiAwalBenar() {
        val cart = Cart.EMPTY
        assertTrue(cart.isEmpty)
        assertEquals(0, cart.totalQuantity)
        assertEquals(0, cart.quantityOf("k01"))
        assertTrue(cart.lines(products).isEmpty())
        assertEquals(0, cart.total(products))
    }

    @Test
    fun tambahProdukMenaikkanJumlahDanSubtotal() {
        val cart = Cart.EMPTY.add(kopi).add(kopi)
        assertFalse(cart.isEmpty)
        assertEquals(2, cart.quantityOf("k01"))
        assertEquals(2, cart.totalQuantity)
        val lines = cart.lines(products)
        assertEquals(1, lines.size)
        assertEquals(96000, lines.first().subtotal)
    }

    @Test
    fun kurangiJumlahProdukDanHapusSaatNol() {
        val twoItems = Cart.EMPTY.add(kopi).add(kopi)
        val oneItem = twoItems.decrease("k01")
        assertEquals(1, oneItem.quantityOf("k01"))
        assertFalse(oneItem.isEmpty)

        val emptyAgain = oneItem.decrease("k01")
        assertTrue(emptyAgain.isEmpty)
        assertEquals(0, emptyAgain.quantityOf("k01"))
    }

    @Test
    fun hapusProdukLangsungMenghilangkanItem() {
        val cart = Cart.EMPTY.add(kopi).add(kopi).add(kemplang)
        val updated = cart.remove("k01")
        assertEquals(0, updated.quantityOf("k01"))
        assertEquals(1, updated.quantityOf("c02"))
        assertEquals(18000, updated.total(products))
    }

    @Test
    fun batasMaksimalSembilanPuluhSembilanProduk() {
        var cart = Cart.EMPTY
        repeat(Cart.MAX_QUANTITY + 10) {
            cart = cart.add(kopi)
        }
        assertEquals(Cart.MAX_QUANTITY, cart.quantityOf("k01"))
        assertEquals(99, cart.totalQuantity)
    }

    @Test
    fun encodeDanDecodeMengembalikanIsiKeranjang() {
        val original = Cart.EMPTY.add(kopi).add(kopi).add(kemplang).add(gelas)
        val encoded = original.encode()
        val decoded = Cart.decode(encoded)
        assertEquals(2, decoded.quantityOf("k01"))
        assertEquals(1, decoded.quantityOf("c02"))
        assertEquals(1, decoded.quantityOf("a01"))
        assertEquals(original, decoded)
    }

    @Test
    fun decodeDataRusakTidakMenyebabkanCrash() {
        val cart = Cart.decode("k01:3,,rusak,k02:abc,k03:-2,c01:150,c02:1:2,:4")
        assertEquals(3, cart.quantityOf("k01"))
        assertEquals(1, cart.lines(products).size)
        assertTrue(Cart.decode("").isEmpty)
        assertTrue(Cart.decode("   ").isEmpty)
    }

    @Test
    fun pencarianProdukTidakMembedakanHurufBesarKecil() {
        val result = filterProducts(products, category = null, keyword = "  KOPI ", sort = SortMode.DEFAULT)
        assertEquals(listOf("k03", "a02"), result.map { it.id })
    }

    @Test
    fun filterKategoriDanPengurutanBekerjaBersamaan() {
        val camilanMurah = filterProducts(products, Category.CAMILAN, keyword = "", sort = SortMode.CHEAPEST)
        assertEquals(listOf("c02", "c03", "c01"), camilanMurah.map { it.id })

        val camilanMahal = filterProducts(products, Category.CAMILAN, keyword = "", sort = SortMode.PRICIEST)
        assertEquals(listOf("c01", "c03", "c02"), camilanMahal.map { it.id })

        val kopiAbjad = filterProducts(products, Category.KOPI, keyword = "robusta", sort = SortMode.NAME)
        assertEquals(listOf("k02", "k01"), kopiAbjad.map { it.id })

        val kosong = filterProducts(products, Category.PERALATAN, keyword = "keripik", sort = SortMode.DEFAULT)
        assertTrue(kosong.isEmpty())
    }

    @Test
    fun formatRupiahDanValidasiNamaAlamat() {
        assertEquals("Rp0", formatRupiah(0))
        assertEquals("Rp48.000", formatRupiah(48000))
        assertEquals("Rp1.250.000", formatRupiah(1250000))

        assertNotNull(validateName(""))
        assertNotNull(validateName("  Al "))
        assertNull(validateName("Ani"))
        assertNull(validateName("Rani Putri"))

        assertNotNull(validateAddress(""))
        assertNotNull(validateAddress("Jl. Mawar"))
        assertNull(validateAddress("Jl. Mawar No. 5, Bandar Lampung"))
    }

    @Test
    fun pesanDanUrlWhatsAppMenggunakanEncodingPersenDuaPuluh() {
        val lines = Cart.EMPTY.add(kopi).add(kopi).add(kemplang).lines(products)
        val message = buildOrderMessage(lines, " Rani Putri ", " Jl. Mawar No. 5, Bandar Lampung ")
        assertTrue(message.contains("Halo $STORE_NAME"))
        assertTrue(message.contains("1. Robusta Sangrai Biji 250 g x2 = Rp96.000"))
        assertTrue(message.contains("2. Kemplang Panggang 150 g x1 = Rp18.000"))
        assertTrue(message.contains("Total: Rp114.000"))
        assertTrue(message.contains("Nama: Rani Putri"))
        assertTrue(message.contains("Alamat: Jl. Mawar No. 5, Bandar Lampung"))

        val url = buildWhatsAppUrl(message)
        assertTrue(url.startsWith("https://wa.me/$WHATSAPP_NUMBER?text="))
        assertFalse(url.contains(" "))
        assertFalse(url.contains("\n"))
        assertTrue(url.contains("%20"))
        assertTrue(url.contains("%0A"))
    }
}
