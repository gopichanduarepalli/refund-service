package com.skybound.refund_service.repository

import com.skybound.refund_service.entity.Refund
import com.skybound.refund_service.entity.Transaction
import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import com.skybound.refund_service.enums.RefundStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import java.time.LocalDateTime
import java.util.*

interface RefundRepository :
    JpaRepository<Refund, Long>,
    JpaSpecificationExecutor<Refund> {

    fun findByRefundId(refundId: String): Optional<Refund>

    fun findByIdempotencyKey(idempotencyKey: String): Optional<Refund>

    fun findByTransaction(transaction: Transaction): List<Refund>

    fun findByStatus(status: RefundStatus): List<Refund>

    fun findByRequestedCurrency(currency: Currency): List<Refund>

    fun findByReason(reason: RefundReason): List<Refund>

    fun findByCreatedAtBetween(
        start: LocalDateTime,
        end: LocalDateTime
    ): List<Refund>
}