package com.skybound.refund_service.service

import com.skybound.refund_service.dto.CurrencyConversionResponse
import com.skybound.refund_service.enums.Currency
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDateTime

@Service
class CurrencyService {

    private val exchangeRates = mapOf(

        Pair(Currency.SGD, Currency.AUD) to BigDecimal("1.12"),
        Pair(Currency.AUD, Currency.SGD) to BigDecimal("0.89"),

        Pair(Currency.SGD, Currency.IDR) to BigDecimal("12500"),
        Pair(Currency.IDR, Currency.SGD) to BigDecimal("0.00008"),

        Pair(Currency.SGD, Currency.PHP) to BigDecimal("42"),
        Pair(Currency.PHP, Currency.SGD) to BigDecimal("0.024"),

        Pair(Currency.SGD, Currency.VND) to BigDecimal("19000"),
        Pair(Currency.VND, Currency.SGD) to BigDecimal("0.000053"),

        Pair(Currency.AUD, Currency.IDR) to BigDecimal("11200"),
        Pair(Currency.IDR, Currency.AUD) to BigDecimal("0.000089"),

        Pair(Currency.AUD, Currency.PHP) to BigDecimal("37.5"),
        Pair(Currency.PHP, Currency.AUD) to BigDecimal("0.0267"),

        Pair(Currency.AUD, Currency.VND) to BigDecimal("17000"),
        Pair(Currency.VND, Currency.AUD) to BigDecimal("0.000059")
    )

    fun convert(
        amount: BigDecimal,
        from: Currency,
        to: Currency
    ): CurrencyConversionResponse {

        if (from == to) {
            return CurrencyConversionResponse(
                amount,
                amount,
                BigDecimal.ONE,
                LocalDateTime.now()
            )
        }

        val rate = exchangeRates[Pair(from, to)]
            ?: throw RuntimeException("Exchange rate not available")

        val converted = amount.multiply(rate)
            .setScale(2, RoundingMode.HALF_UP)

        return CurrencyConversionResponse(
            amount,
            converted,
            rate,
            LocalDateTime.now()
        )
    }
}