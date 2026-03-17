package com.ecommerce.payment.service;

import java.math.BigDecimal;

import com.ecommerce.payment.dto.GatewayOrderResponse;
import com.razorpay.RazorpayException;

public interface PaymentGateway {

	GatewayOrderResponse createOrder(String orderId, BigDecimal amount) throws RazorpayException;
}
