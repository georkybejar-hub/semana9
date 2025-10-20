package com.example.ejercicio1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.ejercicio1.viewmodel.ProductViewModel

@Composable
fun ProductDetailScreen(navController: NavHostController, viewModel: ProductViewModel, productId: Int) {
    viewModel.loadProductById(productId)
    val productState = viewModel.selected.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
        }

        productState.value?.let { product ->
            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                modifier = Modifier.fillMaxWidth().height(250.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = product.title, style = MaterialTheme.typography.titleLarge)
            Text(text = "S/ ${"%.2f".format(product.price)}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Categoría: ${product.category}", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = product.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(18.dp))
            Button(onClick = { /* acción */ }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("Agregar al carrito")
            }
        } ?: run {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}
