package com.rahul.expensemanager.data

import java.math.BigDecimal
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object MoneyUtils {
    private val indianLocale = Locale("en", "IN")
    private val amountPattern = Regex("^\\d+(\\.\\d{1,2})?$")

    /**
     * Converts a decimal rupee string (e.g. "100.50") to exact integer paise (10050L).
     * Rejects zero, negative values, invalid characters, and more than 2 decimal places.
     */
    fun parseAmountToPaise(input: String): Long? {
        val cleaned = input.trim().replace(",", "")
        if (cleaned.isEmpty() || !amountPattern.matches(cleaned)) return null
        return try {
            val paise = BigDecimal(cleaned)
                .multiply(BigDecimal(100))
                .longValueExact()
            if (paise > 0L) paise else null
        } catch (_: Exception) {
            null
        }
    }

    /**
     * Formats integer paise into Indian Rupee format (e.g. 12500050L -> "₹1,25,000.50").
     */
    fun formatPaise(paise: Long): String {
        val isNegative = paise < 0L
        val abs = if (isNegative) -paise else paise
        val rupees = abs / 100L
        val remainingPaise = abs % 100L
        val intFormat = NumberFormat.getIntegerInstance(indianLocale)
        val prefix = if (isNegative) "-₹" else "₹"
        return "$prefix${intFormat.format(rupees)}.${remainingPaise.toString().padStart(2, '0')}"
    }
}

object DateUtils {
    private val isoFormat: SimpleDateFormat
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    private val displayFormat: SimpleDateFormat
        get() = SimpleDateFormat("dd MMM yyyy", Locale("en", "IN"))

    fun todayKey(): String = isoFormat.format(Date())

    fun utcMillisToDateKey(utcMillis: Long): String {
        val utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            timeInMillis = utcMillis
        }
        val year = utcCal.get(Calendar.YEAR)
        val month = utcCal.get(Calendar.MONTH) + 1
        val day = utcCal.get(Calendar.DAY_OF_MONTH)
        return "%04d-%02d-%02d".format(Locale.US, year, month, day)
    }

    fun formatDisplay(dateKey: String): String {
        return try {
            val parsed = isoFormat.parse(dateKey)
            if (parsed != null) displayFormat.format(parsed) else dateKey
        } catch (_: Exception) {
            dateKey
        }
    }
}