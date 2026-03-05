package com.ecommerce.order.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ecommerce.order.client.InventoryFeignClient;
import com.ecommerce.order.dto.InventoryResponse;
import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.dto.OrderResponse;
import com.ecommerce.order.entity.Order;
import com.ecommerce.order.event.OrderPlacedEvent;
import com.ecommerce.order.kafka.OrderEventProducer;
import com.ecommerce.order.mapper.OrderMapper;
import com.ecommerce.order.repository.OrderRepositiry;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	private final OrderRepositiry orderRepo;
	private final OrderMapper orderMapper;
	private final InventoryFeignClient inventoryFeignClient;

	private final OrderEventProducer orderEventProducer;
	
	@Override
	public OrderResponse placeOrder(OrderRequest request) {
		InventoryResponse inventory = inventoryFeignClient.isInStock(request.getSkuCode());
		if(!inventory.isInStock()) {
			throw new RuntimeException("Product is out of Stock");
		}
		Order entity = orderMapper.toEntity(request);
		String orderId = UUID.randomUUID().toString();
		entity.setOrderNumber(orderId);
		entity.setOrderStatus("CREATED");
		Order save = orderRepo.save(entity);
		
		//Kafka call

		OrderPlacedEvent event=new OrderPlacedEvent();
		event.setEventId(UUID.randomUUID().toString());
		event.setOrderId(orderId);
		event.setSkuCode(request.getSkuCode());
		event.setQuantity(request.getQuantity());
		event.setEventTime(LocalDateTime.now());
		
		orderEventProducer.sendOrderEvent(event);
		
		
		return orderMapper.toResponse(save);
	}

}
