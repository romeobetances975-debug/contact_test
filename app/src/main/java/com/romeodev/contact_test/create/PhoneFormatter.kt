package com.romeodev.contact_test.create

object PhoneFormatter {
    /**
     * Format a US/DO (NANP) phone number as the user types.
     * - Strips all non-digits.
     * - Supports optional leading country code '1'.
     * - Limits to 11 digits total (1 + 10) or 10 digits if no country code.
     * - Formats progressively:
     *   +1 (AAA) BBB-CCCC or (AAA) BBB-CCCC
     */
    fun formatUsOrDo(input: String): String {
        val digitsRaw = input.filter { it.isDigit() }
        if (digitsRaw.isEmpty()) return ""

        // Limit digits to at most 11 and ensure that if >10 and first isn't 1, we treat first 10 only
        val digits = when {
            digitsRaw.length > 11 -> digitsRaw.take(11)
            else -> digitsRaw
        }

        return if (digits.first() == '1') {
            val rest = digits.drop(1).take(10)
            "+1 ${formatLocal(rest)}".trimEnd()
        } else {
            formatLocal(digits.take(10))
        }
    }

    private fun formatLocal(rest: String): String {
        val len = rest.length
        return when {
            len == 0 -> ""
            len <= 3 -> "(${rest}"
            len <= 6 -> "(${rest.take(3)}) ${rest.drop(3)}"
            else -> "(${rest.take(3)}) ${rest.drop(3).take(3)}-${rest.drop(6)}"
        }
    }
}
