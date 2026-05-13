package com.ekranfotografim.feature.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ekranfotografim.feature.search.vm.SearchViewModel

@Composable
fun SearchScreen(onOpenDetail: (String) -> Unit, vm: SearchViewModel = hiltViewModel()) {
    val items by vm.items.collectAsStateWithLifecycle()
    var q by remember { mutableStateOf("") }
    Column {
        OutlinedTextField(value = q, onValueChange = { q = it; vm.setQuery(it) }, label = { Text("Ara") })
        LazyColumn {
            items(items) {
                Text("${it.title} | ${it.text}", modifier = androidx.compose.ui.Modifier.clickable { onOpenDetail(it.id) })
            }
        }
    }
}
