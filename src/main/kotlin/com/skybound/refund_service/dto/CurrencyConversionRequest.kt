package com.skybound.refund_service.dto

import com.skybound.refund_service.enums.Currency
import java.math.BigDecimal

data class CurrencyConversionRequest(

    val amount: BigDecimal,

    val from: Currency,

    val to: Currency
)