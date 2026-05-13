package com.ekranfotografim.domain.model

data class Screenshot(
    val id: String,
    val uri: String,
    val title: String,
    val text: String,
    val category: String,
    val createdAt: Long,
    val reasonHint: String
)
