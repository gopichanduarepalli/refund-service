package com.skybound.refund_service.entity

import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.PaymentMethod
import com.skybound.refund_service.enums.ProcessorType
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "transactions")
class Transaction(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(unique = true, nullable = false)
    var transactionId: String,

    @Column(nullable = false, precision = 19, scale = 2)
    var originalAmount: BigDecimal,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var currency: Currency,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var paymentMethod: PaymentMethod,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var processor: ProcessorType,

    @Column(nullable = false)
    var customerName: String,

    var createdAt: LocalDateTime = LocalDateTime.now()
)