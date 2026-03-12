package com.dailyquotes.app.domain.model

data class Quote(
    val id: String,
    val content: String,
    val author: String,
    val tags: List<String> = emptyList(),
    val dateShown: Long? = null,
    val isFavorite: Boolean = false
)
