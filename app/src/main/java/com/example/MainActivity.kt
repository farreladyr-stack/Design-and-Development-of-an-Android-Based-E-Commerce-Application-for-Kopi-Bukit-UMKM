// MainActivity.kt
// Satu-satunya Activity pada aplikasi Kopi Bukit. Menyusun tema, TopAppBar, Snackbar, dan layar utama.
package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

/** Activity utama aplikasi Kopi Bukit. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KopiBukitTheme {
                KopiBukitApp()
            }
        }
    }
}

/**
 * Komponen root aplikasi yang menghubungkan ViewModel keranjang, TopAppBar,
 * katalog beranda, notifikasi Snackbar, dan ModalBottomSheet keranjang.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KopiBukitApp(vm: CartViewModel = viewModel()) {
    val cart by vm.cart.collectAsStateWithLifecycle()
    var showCart by rememberSaveable { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Filled.LocalCafe,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                },
                title = {
                    Text(
                        text = STORE_NAME,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    TextButton(
                        onClick = { showCart = true },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .semantics {
                                contentDescription = "Buka keranjang belanja, ${cart.totalQuantity} item"
                            }
                            .testTag("cart_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingCart,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(
                            text = "Keranjang (${cart.totalQuantity})",
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        HomeScreen(
            cart = cart,
            modifier = Modifier.padding(innerPadding),
            onAdd = { product ->
                val added = vm.add(product)
                scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    val message = if (added) {
                        "${product.name} masuk keranjang"
                    } else {
                        "Maksimal ${Cart.MAX_QUANTITY} item untuk ${product.name}"
                    }
                    snackbarHostState.showSnackbar(message)
                }
            }
        )
    }

    if (showCart) {
        CartSheet(
            cart = cart,
            onDismiss = { showCart = false },
            onAdd = { product -> vm.add(product) },
            onDecrease = vm::decrease,
            onRemove = vm::remove,
            onClear = vm::clear
        )
    }
}
