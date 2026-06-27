package com.skybound.refund_service.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class CurrencyConversionResponse(

    val originalAmount: BigDecimal,

    val convertedAmount: BigDecimal,

    val exchangeRate: BigDecimal,

    val timestamp: LocalDateTime
)