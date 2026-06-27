package com.skybound.refund_service.dto

import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

data class CreateRefundRequest(

    @field:NotBlank
    val transactionId: String,

    @field:NotNull
    @field:DecimalMin("0.01")
    val refundAmount: BigDecimal,

    @field:NotNull
    val currency: Currency,

    @field:NotNull
    val reason: RefundReason,

    @field:NotBlank
    val idempotencyKey: String
)