package com.ecommerce.order.mapper;

import org.springframework.stereotype.Component;

import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.entity.Order;

@Component
public class OrderMapper {

	
	public Order toEntity(OrderRequest request) {
		return Order.builder()
				.skuCode(request.getSkuCode())
				.quantity(request.getQuantity())
				.price(request.getPrice())
				.build();
	}
	
	public OrderResponse toResponse(Order order) {
		return OrderResponse.builder()
				.orderNumber(order.getOrderNumber())
				.orderStatus(order.getOrderStatus())
				.build();
	}
}
