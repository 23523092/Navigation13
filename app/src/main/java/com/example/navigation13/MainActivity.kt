package com.example.navigation13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.navigation13.ui.theme.Navigation13Theme
import kotlinx.serialization.Serializable


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation13Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Home) {
        composable<Home> {
            HomeScreen(
                onNavigateToDetails = { productName, quantity ->
                    navController.navigate(OrderDetails(productName, quantity))
                }
            )
        }
        composable<OrderDetails> { backStackEntry ->
            val args = backStackEntry.toRoute<OrderDetails>()
            OrderDetailsScreen(
                navController = navController,
                productName = args.productName,
                quantity = args.quantity
            )
        }
    }
}

@Composable
fun HomeScreen(onNavigateToDetails: (String, Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Layar Beranda", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))
        Button(onClick = { onNavigateToDetails("Android TV", 1) }) {
            Text("Pesan Android TV")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { onNavigateToDetails("Jetpack Compose Book", 5) }) {
            Text("Pesan Buku")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderDetailsScreen(navController: NavController, productName: String, quantity: Int) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detail Pesanan") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Anda telah memesan:", fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Produk: $productName", fontSize = 18.sp)
            Text("Jumlah: $quantity", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("Kembali ke Beranda")
            }
        }
    }
}

@Preview(showBackground = true, name = "Order Details Preview")
@Composable
fun OrderDetailsScreenPreview() {
    Navigation13Theme {
        // Pratinjau untuk OrderDetailsScreen.
        // Kita perlu membuat NavController palsu dan memberikan data contoh.
        OrderDetailsScreen(
            navController = rememberNavController(),
            productName = "Contoh Produk",
            quantity = 10
        )
    }
}
