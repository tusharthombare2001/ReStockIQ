package com.inventory.restockiq.event;

public class LowStockEvent {
	
	private final Long productId;
	private final int remainingStock;
	
	public LowStockEvent(Long productId, int remainingStock) {
		this.productId = productId;
		this.remainingStock = remainingStock;
	}
	
	
	public Long getProductId() {
	    return productId;
	}

	public int getRemainingStock() {
	    return remainingStock;
	}

}
