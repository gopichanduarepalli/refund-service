package com.skybound.refund_service.specification

import com.skybound.refund_service.entity.Refund
import com.skybound.refund_service.enums.Currency
import com.skybound.refund_service.enums.RefundReason
import com.skybound.refund_service.enums.RefundStatus
import org.springframework.data.jpa.domain.Specification
import java.time.LocalDateTime

object RefundSpecification {

    fun filterBy(

        status: RefundStatus?,

        currency: Currency?,

        reason: RefundReason?,

        from: LocalDateTime?,

        to: LocalDateTime?

    ): Specification<Refund> {

        return Specification { root, _, cb ->

            val predicates = mutableListOf<jakarta.persistence.criteria.Predicate>()

            status?.let {
                predicates.add(
                    cb.equal(root.get<RefundStatus>("status"), it)
                )
            }

            currency?.let {
                predicates.add(
                    cb.equal(root.get<Currency>("requestedCurrency"), it)
                )
            }

            reason?.let {
                predicates.add(
                    cb.equal(root.get<RefundReason>("reason"), it)
                )
            }

            if (from != null && to != null) {
                predicates.add(
                    cb.between(
                        root.get("createdAt"),
                        from,
                        to
                    )
                )
            }

            cb.and(*predicates.toTypedArray())
        }
    }
}