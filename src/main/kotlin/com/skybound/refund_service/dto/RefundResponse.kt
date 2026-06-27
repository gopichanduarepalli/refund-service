package com.skybound.refund_service.dto

import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class RefundResponse(

    val refundId: String,

    val transactionId: String,

    val requestedAmount: BigDecimal,

    val requestedCurrency: Currency,

    val originalRefundAmount: BigDecimal,

    val originalCurrency: Currency,

    val exchangeRate: BigDecimal,

    val status: RefundStatus,

    val createdAt: LocalDateTime
)