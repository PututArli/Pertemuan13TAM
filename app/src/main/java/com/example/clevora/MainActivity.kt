package com.example.clevora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import data.model.Layanan
import data.repository.LayananRepository

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val repository = remember { LayananRepository() }
            var list by remember { mutableStateOf<List<Layanan>>(emptyList()) }
            var loading by remember { mutableStateOf(true) }
            var error by remember { mutableStateOf(false) }

            LaunchedEffect(Unit) {
                val result = repository.getLayanan()
                list = result
                error = result.isEmpty()
                loading = false
            }

            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (loading) CircularProgressIndicator()
                else if (error) Text("Gagal memuat data")
                else LazyColumn(contentPadding = PaddingValues(16.dp)) {
                    items(list) { item ->
                        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                AsyncImage(
                                    model = item.imageUrl,
                                    contentDescription = null,
                                    modifier = Modifier.height(150.dp)
                                )
                                Text(item.nama, style = MaterialTheme.typography.titleLarge)
                                Text(item.deskripsi)
                                Text("Rp ${item.harga}")
                            }
                        }
                    }
                }
            }
        }
    }
}