package com.ecommerce.payment.dto;

import java.math.BigDecimal;

import com.ecommerce.payment.enums.PaymentMethod;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestPayment {
	@NotNull
	private String orderId;
	@NotNull
	private BigDecimal amount;
	private PaymentMethod paymnetMethod;
}
