package com.example.stockpro.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.stockpro.model.Producto
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun CatalogoproductosScreen(
    navController  : NavController,
    viewModel      : StockViewModel,
    nombreOperario : String
) {

    var mostrarCritico by remember { mutableStateOf(false) }


    val listaAMostrar: List<Producto> =
        if (mostrarCritico) viewModel.obtenerProductosEnRiesgo()
        else viewModel.productos

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("reporte") }) {
                Icon(Icons.Filled.Assessment, contentDescription = "Ver Reporte")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Nombre del operario recibido por navegación
            Text(
                text       = "Operario: $nombreOperario",
                fontSize   = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))


            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick  = { mostrarCritico = false },
                    colors   = ButtonDefaults.buttonColors(
                        containerColor = if (!mostrarCritico) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) { Text("Ver Todo") }

                Button(
                    onClick  = { mostrarCritico = true },
                    colors   = ButtonDefaults.buttonColors(
                        containerColor = if (mostrarCritico) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) { Text("Stock Crítico") }
            }

            Spacer(modifier = Modifier.height(12.dp))


            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(
                    items = listaAMostrar,
                    key   = { it.id }
                ) { producto ->
                    ProductoCard(
                        producto   = producto,
                        onClick    = { navController.navigate("edicion/${producto.id}") }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductoCard(producto: Producto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text       = producto.nombre,
                fontWeight = FontWeight.Bold,
                fontSize   = 16.sp
            )
            Text("Precio: \$${String.format("%.2f", producto.precio)}")
            Text(
                text  = "Stock: ${producto.stockActual}",
                color = if (producto.stockActual < 5) Color.Red else Color.Unspecified,
                fontWeight = if (producto.stockActual < 5) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}