package com.example.sahanaprabhakardemo.utils

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs

fun getFormattedPrice(value: Double): String {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
    formatter.maximumFractionDigits = 2
    formatter.minimumFractionDigits = 2

    val formatted = formatter.format(abs(value))

    return if (value >= 0) {
        "₹$formatted"
    } else {
        "-₹$formatted"
    }
}
