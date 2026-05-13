package com.ekranfotografim.feature.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ekranfotografim.feature.detail.vm.DetailViewModel

@Composable
fun DetailScreen(id: String, vm: DetailViewModel = hiltViewModel()) {
    val item by vm.item.collectAsStateWithLifecycle()
    val insights by vm.insights.collectAsStateWithLifecycle()
    LaunchedEffect(id) { vm.load(id) }
    Column {
        Text(item?.title ?: "Yükleniyor")
        Text(item?.text ?: "")
        LazyColumn { items(insights) { Text("• $it") } }
    }
}
