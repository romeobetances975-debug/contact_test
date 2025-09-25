package com.romeodev.contact_test

import com.romeodev.contact_test.create.PhoneFormatter
import org.junit.Assert.assertEquals
import org.junit.Test

class PhoneFormatterTest {

    @Test
    fun formats_us_and_do_numbers() {
        assertEquals("(809) 555-1234", PhoneFormatter.formatUsOrDo("8095551234"))
        assertEquals("+1 (809) 555-1234", PhoneFormatter.formatUsOrDo("18095551234"))
        assertEquals("(212) 555-1234", PhoneFormatter.formatUsOrDo("212-555 1234"))
    }

    @Test
    fun formats_partial_input_progressively() {
        assertEquals("(8", PhoneFormatter.formatUsOrDo("8"))
        assertEquals("(809", PhoneFormatter.formatUsOrDo("809"))
        assertEquals("(809) 5", PhoneFormatter.formatUsOrDo("8095"))
        assertEquals("(809) 555", PhoneFormatter.formatUsOrDo("809555"))
        assertEquals("(809) 555-1", PhoneFormatter.formatUsOrDo("8095551"))
    }

    @Test
    fun formats_with_country_code() {
        assertEquals("+1 (809", PhoneFormatter.formatUsOrDo("1809"))
        assertEquals("+1 (809) 555", PhoneFormatter.formatUsOrDo("1809555"))
    }
}
