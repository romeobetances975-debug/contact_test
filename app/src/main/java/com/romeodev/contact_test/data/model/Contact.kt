package com.romeodev.contact_test.data.model

import java.util.UUID


data class Contact(
    val id: String = UUID.randomUUID().toString(),
    val firstName: String,
    val lastName: String,
    val phone: String,
    val imageUrl: String
) {
    fun matches(query: String): Boolean {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return true
        return firstName.lowercase().contains(q) ||
                lastName.lowercase().contains(q) ||
                phone.lowercase().contains(q)
    }
}