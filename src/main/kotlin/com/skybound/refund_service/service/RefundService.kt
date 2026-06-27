package com.skybound.refund_service.service

import com.skybound.refund_service.dto.CreateRefundRequest
import com.skybound.refund_service.dto.RefundResponse
import com.skybound.refund_service.dto.ReportResponse
import com.skybound.refund_service.entity.Refund
import com.skybound.refund_service.entity.Transaction
import com.skybound.refund_service.enums.RefundStatus
import com.skybound.refund_service.exception.InvalidRefundException
import com.skybound.refund_service.exception.ResourceNotFoundException
import com.skybound.refund_service.repository.RefundRepository
import com.skybound.refund_service.repository.TransactionRepository
import org.springframework.stereotype.Service
import com.skybound.refund_service.specification.RefundSpecification
import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import org.springframework.scheduling.annotation.Scheduled
import java.time.LocalDateTime
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.util.*

@Service
class RefundService(
    private val transactionRepository: TransactionRepository,
    private val refundRepository: RefundRepository,
    private val currencyService: CurrencyService
) {

    private fun checkIdempotency(key: String): Refund? {
        return refundRepository.findByIdempotencyKey(key).orElse(null)
    }

    private fun getTransaction(transactionId: String): Transaction {

        return transactionRepository.findByTransactionId(transactionId)
            .orElseThrow {
                ResourceNotFoundException(
                    "Transaction $transactionId not found"
                )
            }
    }

    private fun getTotalRefunded(transaction: Transaction): BigDecimal {

        return refundRepository.findByTransaction(transaction)
            .filter { it.status != RefundStatus.FAILED && it.status != RefundStatus.CANCELLED }
            .fold(BigDecimal.ZERO) { total, refund ->
                total + refund.originalRefundAmount
            }
    }

    private fun validateRefundAmount(
        transaction: Transaction,
        refundAmount: BigDecimal
    ) {

        val alreadyRefunded = getTotalRefunded(transaction)

        val remaining = transaction.originalAmount.subtract(alreadyRefunded)

        if (refundAmount > remaining) {
            throw InvalidRefundException(
                "Refund exceeds remaining refundable amount. Remaining: $remaining"
            )
        }
    }

    @Transactional
    fun createRefund(
        request: CreateRefundRequest
    ): RefundResponse {

        // Step 1: Check idempotency
        val existingRefund = checkIdempotency(request.idempotencyKey)
        if (existingRefund != null) {
            return buildRefundResponse(existingRefund)
        }

        // Step 2: Validate transaction
        val transaction = getTransaction(request.transactionId)

        // Step 3: Validate refund amount
        validateRefundAmount(transaction, request.refundAmount)

        // Step 4: Currency conversion
        val conversion =
            currencyService.convert(
                request.refundAmount,
                request.currency,
                transaction.currency
            )

        // Step 5: Create refund entity
        val refund = Refund(
            refundId = UUID.randomUUID().toString(),

            transaction = transaction,

            requestedAmount = request.refundAmount,

            requestedCurrency = request.currency,

            originalRefundAmount = conversion.convertedAmount,

            originalCurrency = transaction.currency,

            exchangeRate = conversion.exchangeRate,

            status = RefundStatus.PENDING,

            reason = request.reason,

            idempotencyKey = request.idempotencyKey
        )

        refundRepository.save(refund)

        return buildRefundResponse(refund)
    }

    private fun buildRefundResponse(
        refund: Refund
    ): RefundResponse {

        return RefundResponse(

            refundId = refund.refundId,

            transactionId = refund.transaction.transactionId,

            requestedAmount = refund.requestedAmount,

            requestedCurrency = refund.requestedCurrency,

            originalRefundAmount = refund.originalRefundAmount,

            originalCurrency = refund.originalCurrency,

            exchangeRate = refund.exchangeRate,

            status = refund.status,

            createdAt = refund.createdAt
        )
    }

    fun getRefund(refundId: String): RefundResponse {

        val refund = refundRepository.findByRefundId(refundId)
            .orElseThrow {
                ResourceNotFoundException("Refund not found")
            }

        return buildRefundResponse(refund)
    }

    fun getRefundsByTransaction(
        transactionId: String
    ): List<RefundResponse> {

        val transaction = getTransaction(transactionId)

        return refundRepository.findByTransaction(transaction)
            .map { buildRefundResponse(it) }
    }

    fun getRefunds(

        status: RefundStatus?,

        currency: Currency?,

        reason: RefundReason?,

        from: LocalDateTime?,

        to: LocalDateTime?

    ): List<RefundResponse> {

        val specification =
            RefundSpecification.filterBy(
                status,
                currency,
                reason,
                from,
                to
            )

        return refundRepository.findAll(specification)
            .map { buildRefundResponse(it) }
    }

    fun getReport(): ReportResponse {

        val refunds = refundRepository.findAll()

        val completed = refunds.count { it.status == RefundStatus.COMPLETED }.toLong()

        val pending = refunds.count { it.status == RefundStatus.PENDING }.toLong()

        val failed = refunds.count { it.status == RefundStatus.FAILED }.toLong()

        val cancelled = refunds.count { it.status == RefundStatus.CANCELLED }.toLong()

        val total = refunds.size.toLong()

        val refundedAmount = refunds
            .filter { it.status == RefundStatus.COMPLETED }
            .fold(BigDecimal.ZERO) { totalAmount, refund ->
                totalAmount + refund.originalRefundAmount
            }

        val successRate =
            if (total == 0L)
                0.0
            else
                completed * 100.0 / total

        return ReportResponse(

            totalRefunds = total,

            completedRefunds = completed,

            pendingRefunds = pending,

            failedRefunds = failed,

            cancelledRefunds = cancelled,

            successRate = successRate,

            totalRefundedAmount = refundedAmount
        )
    }

    @Scheduled(fixedRate = 30000)
    @Transactional
    fun processPendingRefunds() {

        val pending = refundRepository.findByStatus(RefundStatus.PENDING)

        pending.forEach {

            it.status =
                if ((1..100).random() <= 90)
                    RefundStatus.COMPLETED
                else
                    RefundStatus.FAILED

            it.completedAt = LocalDateTime.now()

            it.updatedAt = LocalDateTime.now()

            refundRepository.save(it)
        }
    }
}
