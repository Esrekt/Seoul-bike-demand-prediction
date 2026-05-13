package com.ekranfotografim.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ekranfotografim.feature.home.vm.HomeViewModel

@Composable
fun HomeScreen(onSearch: () -> Unit, onOpenDetail: (String) -> Unit, vm: HomeViewModel = hiltViewModel()) {
    val items by vm.items.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        Button(onClick = vm::addDemo) { Text("Demo screenshot ekle") }
        Button(onClick = onSearch) { Text("Aramaya git") }
        LazyColumn {
            items(items) {
                Text("${it.title} • ${it.category}", modifier = Modifier.clickable { onOpenDetail(it.id) })
            }
        }
    }
}
