package com.romeodev.contact_test.data.repository

import com.romeodev.contact_test.data.model.Contact
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

class InMemoryContactRepository(
    private val dispatcher: CoroutineDispatcher
) : ContactRepository {
    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    override val contacts: Flow<List<Contact>> = _contacts.asStateFlow()

    override suspend fun add(contact: Contact) = withContext(dispatcher) {
        _contacts.value = _contacts.value + contact
    }

    override suspend fun delete(contact: Contact) = withContext(dispatcher) {
        _contacts.value = _contacts.value.filterNot { it.id == contact.id }
    }

    override suspend fun deleteAll() = withContext(dispatcher) {
        _contacts.value = emptyList()
    }
}