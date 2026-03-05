package com.ecommerce.payment.dto;

import com.ecommerce.payment.enums.PaymentStatus;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class PaymentStatusUpdateRequest {
	@NotNull
	private PaymentStatus paymentStatus;
}
