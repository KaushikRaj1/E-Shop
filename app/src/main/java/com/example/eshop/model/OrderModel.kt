package com.example.eshop.model

import com.google.firebase.Timestamp

data class OrderModel(
    val id: String = "",
    val userId: String = "",
    val date: Timestamp = Timestamp.now(),
    val status: String = "",
    val address: String = "",
    val items: Map<String, Long> = emptyMap(),
)
