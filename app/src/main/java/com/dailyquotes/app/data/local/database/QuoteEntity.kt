package com.dailyquotes.app.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.dailyquotes.app.domain.model.Quote

@Entity(tableName = "quotes")
@TypeConverters(Converters::class)
data class QuoteEntity(
    @PrimaryKey
    val id: String,
    val content: String,
    val author: String,
    val tags: List<String>,
    val dateShown: Long?
) {
    fun toDomain(isFavorite: Boolean = false): Quote {
        return Quote(
            id = id,
            content = content,
            author = author,
            tags = tags,
            dateShown = dateShown,
            isFavorite = isFavorite
        )
    }
}

fun Quote.toEntity(): QuoteEntity {
    return QuoteEntity(
        id = id,
        content = content,
        author = author,
        tags = tags,
        dateShown = dateShown
    )
}
