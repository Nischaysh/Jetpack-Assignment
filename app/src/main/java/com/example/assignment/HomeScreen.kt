package com.example.assignment

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.valentinilk.shimmer.shimmer
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onProductClick: (Product) -> Unit) {

    val vm: HomeViewModel = koinViewModel()

    val mens by vm.mens.collectAsState()
    val electronics by vm.electronics.collectAsState()
    val loading by vm.loading.collectAsState()
    val error by vm.error.collectAsState()

    var tab by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) { vm.loadData() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F7))
            .padding(top = 48.dp)
    ) {

        Text(
            text = "Products",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .background(Color(0xFFE5E5EA), RoundedCornerShape(18.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IosTabItem("Men's Clothing", selected = tab == 0) { tab = 0 }
            IosTabItem("Electronics", selected = tab == 1) { tab = 1 }
        }

        Spacer(Modifier.height(16.dp))

        when {
            loading -> ShimmerList()
            error != null -> Text("Error: $error", modifier = Modifier.padding(20.dp))
            else -> {
                val list = if (tab == 0) mens else electronics
                ProductList(list, onProductClick)
            }
        }
    }
}

@Composable
fun IosTabItem(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable { onClick() }
            .background(
                if (selected) Color.White else Color.Transparent,
                RoundedCornerShape(14.dp)
            )
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color.Black else Color.DarkGray,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ProductList(list: List<Product>, onProductClick: (Product) -> Unit) {
    LazyColumn {
        items(list.size) { i ->
            val p = list[i]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .clickable { onProductClick(p) },
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(p.image),
                        contentDescription = null,
                        modifier = Modifier
                            .size(90.dp)
                            .background(Color(0xFFF0F0F0), RoundedCornerShape(16.dp))
                    )

                    Spacer(Modifier.width(16.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = p.title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = "$${p.price}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF007AFF)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShimmerList() {
    LazyColumn {
        items(6) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .shimmer(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(90.dp)
                        .background(Color.LightGray, RoundedCornerShape(16.dp))
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Box(
                        Modifier
                            .height(20.dp)
                            .fillMaxWidth(0.5f)
                            .background(Color.LightGray, RoundedCornerShape(6.dp))
                    )
                    Spacer(Modifier.height(10.dp))
                    Box(
                        Modifier
                            .height(15.dp)
                            .fillMaxWidth(0.3f)
                            .background(Color.LightGray, RoundedCornerShape(6.dp))
                    )
                }
            }
        }
    }
}
