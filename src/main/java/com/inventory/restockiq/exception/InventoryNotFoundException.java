package com.inventory.restockiq.exception;

public class InventoryNotFoundException extends RuntimeException {
	
	public InventoryNotFoundException(String message) {
		super(message);
	}
	
}
