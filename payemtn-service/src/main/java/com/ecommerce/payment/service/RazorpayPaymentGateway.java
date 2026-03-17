package com.ecommerce.payment.service;

import java.math.BigDecimal;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.ecommerce.payment.dto.GatewayOrderResponse;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RazorpayPaymentGateway implements PaymentGateway{

	private final RazorpayClient razorpayClient;
	
	
	@Override
	public GatewayOrderResponse createOrder(String orderId, BigDecimal amount) throws RazorpayException {
JSONObject options=new JSONObject();

options.put("amount", amount.multiply(BigDecimal.valueOf(100)));
options.put("currency", "INR");
options.put("receipt",orderId);

Order order = razorpayClient.orders.create(options);



		return GatewayOrderResponse.builder()
				.gatewayOrderId(order.get("id"))
				.currency(order.get("currency"))
				.status(order.get("status"))
				.gatewayName("RAZORPAY")
				.build();
	}

}
