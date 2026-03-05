package com.ecommerce.inventory.mapper;

import org.springframework.stereotype.Component;

import com.ecommerce.inventory.dto.InventoryRequest;
import com.ecommerce.inventory.dto.InventoryResponse;
import com.ecommerce.inventory.entity.Inventory;

@Component
public class InventoryMapper {

	public Inventory toEntity(InventoryRequest request) {
		Inventory inventory=new Inventory();
		inventory.setSkuCode(request.getSkuCode());
		inventory.setQuantity(request.getQuantity());
		
		return inventory;
	}
	
	public InventoryResponse toResponse(Inventory inventory) {
		InventoryResponse response=new InventoryResponse();
		
		response.setAvailableQuantity(inventory.getQuantity());
		response.setInStock(inventory.getQuantity()>0);
		response.setSkuCode(inventory.getSkuCode());
		
		return response;
	}
}
