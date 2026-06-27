package com.skybound.refund_service.repository

import com.skybound.refund_service.entity.Transaction
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface TransactionRepository : JpaRepository<Transaction, Long> {

    fun findByTransactionId(transactionId: String): Optional<Transaction>

    fun existsByTransactionId(transactionId: String): Boolean
}