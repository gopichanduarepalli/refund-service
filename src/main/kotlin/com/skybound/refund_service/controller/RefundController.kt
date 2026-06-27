package com.skybound.refund_service.controller

import com.skybound.refund_service.dto.CreateRefundRequest
import com.skybound.refund_service.dto.RefundResponse
import com.skybound.refund_service.dto.ReportResponse
import com.skybound.refund_service.service.RefundService
import jakarta.validation.Valid
import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import com.skybound.refund_service.enums.RefundStatus
import java.time.LocalDateTime
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/refunds")
class RefundController(
    private val refundService: RefundService
) {

    @PostMapping
    fun createRefund(
        @Valid
        @RequestBody request: CreateRefundRequest
    ): RefundResponse {

        return refundService.createRefund(request)
    }

    @GetMapping("/{refundId}")
    fun getRefund(
        @PathVariable refundId: String
    ): RefundResponse {

        return refundService.getRefund(refundId)
    }

    @GetMapping("/transaction/{transactionId}")
    fun getRefundsForTransaction(
        @PathVariable transactionId: String
    ): List<RefundResponse> {

        return refundService.getRefundsByTransaction(transactionId)
    }

    @GetMapping
    fun getRefunds(

        @RequestParam(required = false)
        status: RefundStatus?,

        @RequestParam(required = false)
        currency: Currency?,

        @RequestParam(required = false)
        reason: RefundReason?,

        @RequestParam(required = false)
        from: LocalDateTime?,

        @RequestParam(required = false)
        to: LocalDateTime?

    ): List<RefundResponse> {

        return refundService.getRefunds(
            status,
            currency,
            reason,
            from,
            to
        )
    }

    @GetMapping("/report")
    fun report(): ReportResponse {

        return refundService.getReport()
    }
}