package com.example.vkgapp.domain.model

import com.google.firebase.firestore.DocumentId

data class User(
    @DocumentId
    val id: String = "",
    val email: String,
    val password: String,
    val name: String,
    val username: String
) {
    constructor() : this(email = "", password = "", name = "", username = "")
}