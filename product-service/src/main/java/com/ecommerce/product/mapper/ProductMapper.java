package com.ecommerce.product.mapper;

import org.springframework.stereotype.Component;

import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.entity.Category;
import com.ecommerce.product.entity.Product;

@Component
public class ProductMapper {

	public ProductDto toDto(Product product) {
		return ProductDto.builder()
				.id(product.getId())
				.name(product.getName())
				.description(product.getDescription())
				.price(product.getPrice())
				.discount(product.getDiscount())
				.quantity(product.getQuantity())
				.brand(product.getBrand())
				.imageUrl(product.getImageUrl())
				.categoryId(
						product.getCategory()!=null?
						product.getCategory().getId():null)
				.build();
	}

	public Product toEntity(ProductDto dto, Category category) {
		return Product.builder()
				.id(dto.getId())
				.name(dto.getName())
				.description(dto.getDescription())
				.price(dto.getPrice())
				.discount(dto.getDiscount())
				.quantity(dto.getQuantity())
				.brand(dto.getBrand())
				.imageUrl(dto.getImageUrl())
				.category(category)
				.build();
	}
}
