package com.example.payment_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

	@GetMapping("/payment/{orderId}")
	public String getPayment(@PathVariable String orderId) {
		return "Payment successful for order "+orderId;
	}
}
