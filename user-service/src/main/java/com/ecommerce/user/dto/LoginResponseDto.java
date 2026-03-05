package com.ecommerce.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NotBlank
public class LoginResponseDto {

	private String token;
	private String tokenType="Bearer";
	private Long userId;
	private String email;
	private String name;
}
