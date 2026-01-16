package com.inventory.restockiq.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SellRequest {
	@NotNull
	private Long productId;
	
	@Min(1)
	private int quentityToSell;

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public int getQuentityToSell() {
		return quentityToSell;
	}

	public void setQuentityToSell(int quentityToSell) {
		this.quentityToSell = quentityToSell;
	}
	
	

}
