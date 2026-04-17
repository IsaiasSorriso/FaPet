package com.example.aplicativofapet.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class HomeOption(val title: String, val icon: ImageVector, val route: String, val color: Color)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    val options = listOf(
        HomeOption("Produtos", Icons.Default.ShoppingCart, "products", Color(0xFF4DB6AC)),
        HomeOption("Vendas", Icons.Default.Receipt, "sales", Color(0xFF81C784)),
        HomeOption("Doações", Icons.Default.Favorite, "donations", Color(0xFFFF8A65)),
        HomeOption("Entregas", Icons.Default.LocalShipping, "deliveries", Color(0xFF64B5F6)),
        HomeOption("Parceiros", Icons.Default.Handshake, "partners", Color(0xFFBA68C8)),
        HomeOption("Serviços", Icons.Default.Build, "services", Color(0xFF7986CB)),
        HomeOption("Pets", Icons.Default.Pets, "pets", Color(0xFFFFB74D))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text("FaPet - Gestão Pet", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary) 
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(MaterialTheme.colorScheme.background, Color.White)
                    )
                )
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(8.dp).fillMaxSize()
            ) {
                items(options) { option ->
                    Card(
                        onClick = { onNavigate(option.route) },
                        modifier = Modifier
                            .padding(8.dp)
                            .height(140.dp),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                modifier = Modifier.size(60.dp),
                                shape = RoundedCornerShape(15.dp),
                                color = option.color.copy(alpha = 0.2f)
                            ) {
                                Icon(
                                    option.icon,
                                    contentDescription = option.title,
                                    modifier = Modifier.padding(12.dp).size(32.dp),
                                    tint = option.color
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                option.title,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
