package com.dailyquotes.app.data.remote

import com.dailyquotes.app.domain.model.Quote
import com.google.gson.annotations.SerializedName

data class QuoteDto(
    @SerializedName("_id")
    val id: String,
    @SerializedName("content")
    val content: String,
    @SerializedName("author")
    val author: String,
    @SerializedName("tags")
    val tags: List<String> = emptyList()
) {
    fun toDomain(): Quote {
        return Quote(
            id = id,
            content = content,
            author = author,
            tags = tags
        )
    }
}
