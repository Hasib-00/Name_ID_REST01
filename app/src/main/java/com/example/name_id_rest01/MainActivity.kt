package com.example.name_id_rest01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.name_id_rest01.product.ProductScreen
import com.example.name_id_rest01.product.ProductViewModel
import com.example.name_id_rest01.ui.theme.Name_ID_REST01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val productViewmodel: ProductViewModel = viewModel()  // ViewModel for products

            Name_ID_REST01Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),

                    // Refresh button (FAB)
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = { productViewmodel.fetchProducts() },  // Reload data
                            containerColor = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reload Products",
                                tint = Color.White
                            )
                        }
                    }
                ) { innerPadding ->

                    // Main product screen UI
                    ProductScreen(
                        productViewmodel = productViewmodel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
