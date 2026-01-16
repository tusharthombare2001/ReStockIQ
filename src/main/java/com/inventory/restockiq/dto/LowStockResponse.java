package com.inventory.restockiq.dto;

public class LowStockResponse {
	 private Long productId;
	    private int availableStock;
	    private int reorderLevel;

	    public LowStockResponse(Long productId,
	                            int availableStock,
	                            int reorderLevel) {
	        this.productId = productId;
	        this.availableStock = availableStock;
	        this.reorderLevel = reorderLevel;
	    }

	    public Long getProductId() {
	        return productId;
	    }

	    public int getAvailableStock() {
	        return availableStock;
	    }

	    public int getReorderLevel() {
	        return reorderLevel;
	    }

}
