package com.skybound.refund_service.entity

import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import com.skybound.refund_service.enums.RefundStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "refunds")
class Refund(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(unique = true, nullable = false)
    var refundId: String,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false)
    var transaction: Transaction,

    @Column(nullable = false, precision = 19, scale = 2)
    var requestedAmount: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var requestedCurrency: Currency,

    @Column(nullable = false, precision = 19, scale = 2)
    var originalRefundAmount: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var originalCurrency: Currency,

    @Column(nullable = false, precision = 19, scale = 6)
    var exchangeRate: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: RefundStatus,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var reason: RefundReason,

    @Column(unique = true, nullable =false)
    var idempotencyKey: String,

    var createdAt: LocalDateTime = LocalDateTime.now(),

    var updatedAt: LocalDateTime = LocalDateTime.now(),

    var completedAt: LocalDateTime? = null
)