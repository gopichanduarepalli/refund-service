package com.skybound.refund_service.controller

import com.skybound.refund_service.entity.Transaction
import com.skybound.refund_service.repository.TransactionRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/transactions")
class TransactionController(
    private val transactionRepository: TransactionRepository
) {

    @GetMapping
    fun getAllTransactions(): List<Transaction> {
        return transactionRepository.findAll()
    }

    @GetMapping("/{transactionId}")
    fun getTransaction(
        @PathVariable transactionId: String
    ): Transaction {

        return transactionRepository.findByTransactionId(transactionId)
            .orElseThrow {
                RuntimeException("Transaction not found")
            }
    }
}