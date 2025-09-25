package com.romeodev.contact_test.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.romeodev.contact_test.data.model.Contact
import com.romeodev.contact_test.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactListViewModel @Inject constructor(
    private val repository: ContactRepository
) : ViewModel() {

    private val query = MutableStateFlow("")
    private val selectedIds = MutableStateFlow<Set<String>>(emptySet())

    data class UiState(
        val query: String = "",
        val contacts: List<Contact> = emptyList(),
        val selectedIds: Set<String> = emptySet()
    ) {
        val hasSelection: Boolean get() = selectedIds.isNotEmpty()
    }

    val uiState: StateFlow<UiState> = combine(
        query, repository.contacts, selectedIds
    ) { q, contacts, selected ->
        val filtered = if (q.isBlank()) contacts else contacts.filter { it.matches(q) }
        UiState(query = q, contacts = filtered, selectedIds = selected)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, UiState())

    fun onQueryChange(value: String) { query.value = value }

    fun toggleSelect(contactId: String) {
        val current = selectedIds.value
        selectedIds.value = if (current.contains(contactId)) current - contactId else current + contactId
    }

    fun clearSelection() { selectedIds.value = emptySet() }

    fun deleteSelected() {
        val ids = selectedIds.value
        if (ids.isEmpty()) return
        viewModelScope.launch {
            repository.contacts.stateIn(viewModelScope).value
            uiState.value.contacts.forEach { c ->
                if (ids.contains(c.id)) {
                    repository.delete(c)
                }
            }
            clearSelection()
        }
    }

    fun delete(contactId: String) {
        viewModelScope.launch {
            val contact = uiState.value.contacts.firstOrNull { it.id == contactId } ?: return@launch
            repository.delete(contact)
            if (selectedIds.value.contains(contactId)) {
                selectedIds.value = selectedIds.value - contactId
            }
        }
    }
}