package com.adit.post245_5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class Post(
        @PrimaryKey(autoGenerate = true) val id: Int = 0,
        var username: String,
        var caption: String,
        var imageUri: String
)