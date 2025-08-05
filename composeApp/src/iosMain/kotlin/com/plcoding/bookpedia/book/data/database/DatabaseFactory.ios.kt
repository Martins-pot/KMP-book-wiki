package com.plcoding.bookpedia.book.data.database




import androidx.room.RoomDatabase


actual class DatabaseFactory {



        actual fun create(): RoomDatabase.Builder<FavoriteBookDatabase> {
            error("iOS implementation not available on this machine.")
        }
    }

