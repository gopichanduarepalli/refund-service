package com.skybound.refund_service.controller

import com.skybound.refund_service.dto.CurrencyConversionRequest
import com.skybound.refund_service.dto.CurrencyConversionResponse
import com.skybound.refund_service.service.CurrencyService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/currency")
class CurrencyController(
    private val currencyService: CurrencyService
) {

    @PostMapping("/convert")
    fun convert(
        @RequestBody request: CurrencyConversionRequest
    ): CurrencyConversionResponse {

        return currencyService.convert(
            request.amount,
            request.from,
            request.to
        )
    }
}