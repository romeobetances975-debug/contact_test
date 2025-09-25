package com.romeodev.contact_test

import com.romeodev.contact_test.data.model.Contact
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContactMatchesTest {

    private val contact = Contact(
        firstName = "Juan",
        lastName = "Pérez",
        phone = "+1 809-555-1234",
        imageUrl = "https://picsum.photos/seed/test/400/400"
    )

    @Test
    fun matches_isCaseInsensitive_andSearchesAllFields() {
        assertTrue(contact.matches("juan"))
        assertTrue(contact.matches("PÉREZ"))
        assertTrue(contact.matches("555"))
        assertTrue(contact.matches("809-555"))
    }

    @Test
    fun matches_returnsFalseWhenNotFound() {
        assertFalse(contact.matches("no existe"))
    }

    @Test
    fun matches_returnsTrueForBlankQuery() {
        assertTrue(contact.matches(""))
        assertTrue(contact.matches("   "))
    }
}
