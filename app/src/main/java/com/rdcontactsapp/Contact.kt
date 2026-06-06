package com.rdcontactsapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contacts(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val imagePath: String = "", // Path to image in internal storage
    val name: String = "",
    val phoneNo: String = "",
    val email: String = ""
)