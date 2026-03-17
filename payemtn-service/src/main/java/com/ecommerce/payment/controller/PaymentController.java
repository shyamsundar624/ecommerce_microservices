package com.ecommerce.payment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.dto.PaymentStatusUpdateRequest;
import com.ecommerce.payment.dto.RequestPayment;
import com.ecommerce.payment.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	@PostMapping
	public ResponseEntity<PaymentResponse> createPayment(@RequestBody @Valid RequestPayment payment) {
		PaymentResponse response = paymentService.createPayment(payment);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	@GetMapping("/order/{orderId}")
	public ResponseEntity<PaymentResponse> getByOrderId(@PathVariable("orderId") String orderId){
		return ResponseEntity.ok(paymentService.getPaymentByOrderId(orderId));
	}
	
	@PutMapping("/{paymentId}/status")
public ResponseEntity<PaymentResponse>  updateStatus(@PathVariable("paymentId") Long paymentId, @RequestBody @Valid PaymentStatusUpdateRequest payment){
		return ResponseEntity.ok(paymentService.updatePaymentStatus(paymentId,payment));
	}

	
//	
	
}
