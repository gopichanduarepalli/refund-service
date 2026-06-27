package com.skybound.refund_service.dto

import java.math.BigDecimal

data class ReportResponse(

    val totalRefunds: Long,

    val completedRefunds: Long,

    val pendingRefunds: Long,

    val failedRefunds: Long,

    val cancelledRefunds: Long,

    val successRate: Double,

    val totalRefundedAmount: BigDecimal
)