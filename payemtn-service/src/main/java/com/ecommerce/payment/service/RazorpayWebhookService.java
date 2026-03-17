package com.ecommerce.payment.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.ecommerce.payment.client.InventoryClient;
import com.ecommerce.payment.client.OrderClient;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.enums.PaymentStatus;
import com.ecommerce.payment.repository.PaymentRepository;
import com.razorpay.Utils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class RazorpayWebhookService {

	private final PaymentRepository paymentRepo;
	private final OrderClient orderClient;
	private final InventoryClient inventoryClient;

	@Value("${razorpay.webhool-secret}")
	private String webhookSecret;

	public void processWebhook(String signatur, String payload) {
		verifySignature(signatur, payload);
		JSONObject event = new JSONObject(payload);

		String eventType = event.getString("event");
		log.info("Received RazorpayWebhook event {}", eventType);

		switch (eventType) {
		case "payment.captured" -> handlePaymentSuccess(event);
		case "payment.failed" -> handlePaymentFailure(event);
		default -> log.warn("Unhandled Razorpay Event ", eventType);

		}
	}

	private void handlePaymentFailure(JSONObject event) {
		JSONObject paymentEntity = extractPaymentEntity(event);
		String razorpayOrderId=paymentEntity.getString("order_id");
		
		Payment payment = paymentRepo.findByTansactionId(razorpayOrderId).orElseThrow(()-> new IllegalStateException("Payment not Found for Razorpay OrderId"));
		
		payment.setPaymentStatus(PaymentStatus.FAILED);
		paymentRepo.save(payment);
		
		orderClient.failOrder(payment.getOrderId());//Feign CLient Call
		inventoryClient.rollbackInventory(payment.getOrderId());
	}

	private void handlePaymentSuccess(JSONObject event) {
		JSONObject paymentEntity = extractPaymentEntity(event);
		String razorpayOrderId=paymentEntity.getString("order_id");
		String razorpayPaymentId=paymentEntity.getString("id");
		
		Payment payment = paymentRepo.findByTansactionId(razorpayOrderId).orElseThrow(()-> new IllegalStateException("Payment not Found for Razorpay OrderId"));
		
		payment.setPaymentStatus(PaymentStatus.SUCCESS);
		payment.setGatewayPaymentId(razorpayPaymentId);
		paymentRepo.save(payment);
		
		orderClient.confirmOrder(payment.getOrderId());//Feign CLient Call
		inventoryClient.commitInventory(payment.getOrderId());
	}

	private JSONObject extractPaymentEntity(JSONObject event) {
		
		return event.getJSONObject("payload")
				.getJSONObject("payment")
				.getJSONObject("entity");
		
	}
	private void verifySignature(String signatur, String payload) {

		try {
			Utils.verifyWebhookSignature(payload, signatur, webhookSecret);
		} catch (Exception e) {
			// TODO: handle exception
			log.error("Invalid razorpay webhook signature");
			throw new SecurityException("Invalid razorpay webhook signature");
		}
	}

}
