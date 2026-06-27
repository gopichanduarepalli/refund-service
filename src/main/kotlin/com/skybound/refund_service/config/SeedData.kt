package com.skybound.refund_service.config

import com.skybound.refund_service.entity.Transaction
import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.PaymentMethod
import com.skybound.refund_service.enums.ProcessorType
import com.skybound.refund_service.repository.TransactionRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.math.BigDecimal
import kotlin.random.Random

@Configuration
class SeedData {

    @Bean
    fun loadData(
        transactionRepository: TransactionRepository
    ): CommandLineRunner {

        return CommandLineRunner {

            if (transactionRepository.count() > 0)
                return@CommandLineRunner

            val currencies = Currency.values()
            val methods = PaymentMethod.values()
            val processors = ProcessorType.values()

            repeat(50) { index ->

                val transaction = Transaction(

                    transactionId = "TXN${1000 + index}",

                    originalAmount = BigDecimal(Random.nextInt(10, 2000)),

                    currency = currencies.random(),

                    paymentMethod = methods.random(),

                    processor = processors.random(),

                    customerName = "Customer ${index + 1}"
                )

                transactionRepository.save(transaction)
            }

            println("Seeded 50 Transactions")
        }
    }
}