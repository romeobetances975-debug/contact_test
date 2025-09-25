package com.romeodev.contact_test.data.repository

import com.romeodev.contact_test.data.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    val contacts: Flow<List<Contact>>
    suspend fun add(contact: Contact)
    suspend fun delete(contact: Contact)
    suspend fun deleteAll()
}