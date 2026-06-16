package com.example.stockpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun EdicionStockScreen(
    navController : NavController,
    viewModel     : StockViewModel,
    productoId    : Int
) {

    val producto = viewModel.obtenerProducto(productoId)

    if (producto == null) {

        Column(
            modifier            = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Producto no encontrado")
            Button(onClick = { navController.popBackStack() }) { Text("Volver") }
        }
        return
    }

    Column(
        modifier            = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(producto.nombre,     fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(producto.descripcion, fontSize = 16.sp)
        Spacer(modifier = Modifier.height(24.dp))

        // Stock actual en tamaño grande
        Text(
            text     = "${producto.stockActual}",
            fontSize = 72.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text("unidades en stock", fontSize = 14.sp)

        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {

            // Botón RESTAR: deshabilitado si stock == 0
            Button(
                onClick  = {
                    viewModel.actualizarStock(producto.id, producto.stockActual - 1)
                },
                enabled  = producto.stockActual > 0,
                colors   = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("−  Restar", fontSize = 18.sp)
            }

            // Botón SUMAR
            Button(
                onClick = {
                    viewModel.actualizarStock(producto.id, producto.stockActual + 1)
                }
            ) {
                Text("+  Sumar", fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(
            onClick  = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar y Volver")
        }
    }
}