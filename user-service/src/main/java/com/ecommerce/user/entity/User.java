package com.ecommerce.user.entity;

import java.time.Instant;

import org.bouncycastle.jcajce.provider.asymmetric.Falcon;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Column(nullable = false,unique = true)
	private String email;
	@Column(nullable = false)
	private String password;
	private String phone;
	private String roles;
	
	private Instant createdAt;
	private Instant updatedAt;

	@PrePersist
	public void prePersist() {
		createdAt=Instant.now();
		
	}
	
	@PreUpdate
	public void preUpdate() {
		updatedAt=Instant.now();
	}

}
