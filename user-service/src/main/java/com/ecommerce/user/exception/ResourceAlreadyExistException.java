package com.ecommerce.user.exception;

public class ResourceAlreadyExistException extends RuntimeException{

	public ResourceAlreadyExistException(String msg) {
		super(msg);
	}
}
