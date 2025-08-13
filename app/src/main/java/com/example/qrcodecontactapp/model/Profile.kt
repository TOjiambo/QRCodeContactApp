package com.example.qrcodecontactapp.model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val title: String,
    val phone: String,
    val email: String,
    val address: String,
    val website: String,
    val imageUri: String?
)
