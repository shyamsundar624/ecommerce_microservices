package com.ecommerce.product.dto;

import java.time.LocalDateTime;

import com.ecommerce.product.entity.Category;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {
	private Long id;
	@NotBlank(message = "Product name is Required")
	private String name;
	@NotBlank
	private String description;
	@Positive(message = "Price must be Positive")
	private double price;
	private double discount;
	@Min(value = 0, message = "Quantity must be 0 or more")
	private int quantity;
	private String brand;
	private String imageUrl;
	@NotNull(message = "Category Id is Required")
	private Long categoryId;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
