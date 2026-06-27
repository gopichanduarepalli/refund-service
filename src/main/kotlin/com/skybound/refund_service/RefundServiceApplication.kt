package com.skybound.refund_service

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@EnableScheduling
@SpringBootApplication
class RefundServiceApplication

fun main(args: Array<String>) {
	runApplication<RefundServiceApplication>(*args)
}
