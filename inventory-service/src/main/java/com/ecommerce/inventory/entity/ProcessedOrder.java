package com.ecommerce.inventory.entity;

import java.time.LocalDateTime;

import org.bouncycastle.jcajce.provider.asymmetric.Falcon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

@Entity
@Table(name="processed_order", uniqueConstraints = @UniqueConstraint(columnNames = "orderId"))
public class ProcessedOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, unique = true)
	private String orderId;
	private LocalDateTime processedAt;
}
