package com.ecommerce.payment.dto;

import java.math.BigDecimal;

import com.ecommerce.payment.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
	private Long paymentId;
	private String orderId;
	private BigDecimal amount;
	private PaymentStatus paymentStatus;
	private String transactionId;
}
