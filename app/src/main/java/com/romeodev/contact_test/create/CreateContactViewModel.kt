package com.romeodev.contact_test.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.romeodev.contact_test.data.model.Contact
import com.romeodev.contact_test.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class CreateContactViewModel @Inject constructor(
    private val repository: ContactRepository
) : ViewModel() {

    data class UiState(
        val firstName: String = "",
        val lastName: String = "",
        val phone: String = "",
        val imageUrl: String = defaultRandomImageUrl(),
        val isSaving: Boolean = false
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun onFirstNameChange(value: String) { _uiState.value = _uiState.value.copy(firstName = value) }
    fun onLastNameChange(value: String) { _uiState.value = _uiState.value.copy(lastName = value) }
    fun onPhoneChange(value: String) {
        val formatted = PhoneFormatter.formatUsOrDo(value)
        _uiState.value = _uiState.value.copy(phone = formatted)
    }

    fun randomizeImage() {
        _uiState.value = _uiState.value.copy(imageUrl = defaultRandomImageUrl())
    }

    fun save(onSaved: () -> Unit) {
        val state = _uiState.value
        if (state.firstName.isBlank() || state.lastName.isBlank()) {
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true)
            repository.add(
                Contact(
                    firstName = state.firstName.trim(),
                    lastName = state.lastName.trim(),
                    phone = state.phone.trim(),
                    imageUrl = state.imageUrl
                )
            )
            onSaved()
        }
    }

    companion object {
        private fun defaultRandomImageUrl(): String {
            val seed = UUID.randomUUID().toString()
            return "https://picsum.photos/seed/$seed/400/400"
        }
    }
}