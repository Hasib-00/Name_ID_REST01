package com.example.name_id_rest01.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.name_id_rest01.R

@Preview(showSystemUi = true)
@Composable
fun ProductScreen(
    productViewmodel: ProductViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    // UI state collected from ViewModel
    val products by productViewmodel.products
    val isLoading by productViewmodel.isLoading
    val error by productViewmodel.error

    Column(modifier = Modifier.fillMaxSize()) {

        // Screen title
        Text(
            "Products",
            modifier = Modifier
                .padding(vertical = 25.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        // Loading indicator
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))

            // Error message
        } else if (!error.isNullOrEmpty()) {
            Text(
                "Error: $error",
                color = Color.Red,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            // Product list
        } else {
            LazyColumn {
                items(products) { item ->
                    ProductCard(item.image, item.title, item.price)
                }
            }
        }
    }
}

@Composable
fun ProductCard(img: String, title: String, price: Double) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Product image
        Image(
            painter = rememberAsyncImagePainter(
                model = img,
                placeholder = painterResource(R.drawable.ic_launcher_background),
            ),
            contentDescription = null,
            modifier = Modifier.size(80.dp)
        )

        // Product title and price
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            Text(
                title,
                fontSize = 20.sp,
                maxLines = 2,
                fontWeight = FontWeight.Bold
            )
            Text("$${price}")
        }
    }
}
