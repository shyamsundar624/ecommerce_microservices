package com.ecommerce.payment.service;

import java.awt.desktop.UserSessionEvent.Reason;

import org.springframework.stereotype.Service;

import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.dto.PaymentStatusUpdateRequest;
import com.ecommerce.payment.dto.RequestPayment;
import com.ecommerce.payment.entity.Payment;
import com.ecommerce.payment.enums.PaymentMethod;
import com.ecommerce.payment.enums.PaymentStatus;
import com.ecommerce.payment.exception.PaymentNotFoundException;
import com.ecommerce.payment.repository.PaymentRepository;
import com.ecommerce.payment.util.TransactionGenerator;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepo;

	@Override
	public PaymentResponse createPayment(RequestPayment payment) {
		Payment pay = Payment.builder().orderId(payment.getOrderId()).paymentStatus(PaymentStatus.PENDING)
				.amount(payment.getAmount()).paymnetMethod(payment.getPaymnetMethod())
				.tansactionId(TransactionGenerator.generate()).build();

		Payment save = paymentRepo.save(pay);

		return mapToResponse(save);
	}

	@Override
	public PaymentResponse getPaymentByOrderId(String orderId) {
		Payment payment = paymentRepo.findByOrderId(orderId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment Not Found for this Order Id " + orderId));

		return mapToResponse(payment);
	}

	@Override
	public PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatusUpdateRequest request) {
		Payment payment = paymentRepo.findById(paymentId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment is not Found with Id" + paymentId));

		payment.setPaymentStatus(request.getPaymentStatus());
		Payment save = paymentRepo.save(payment);
		return mapToResponse(save);
	}

	private PaymentResponse mapToResponse(Payment payment) {
		return PaymentResponse.builder().paymentId(payment.getId()).orderId(payment.getOrderId())
				.amount(payment.getAmount()).paymentStatus(payment.getPaymentStatus())
				.transactionId(payment.getTansactionId()).build();
	}

}
