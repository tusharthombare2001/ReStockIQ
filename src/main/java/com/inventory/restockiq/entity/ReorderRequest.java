package com.inventory.restockiq.entity;

import java.time.LocalDateTime;

import com.inventory.restockiq.enums.ReorderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ReorderRequest {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long productId;
	
	private int currentStock;
	
	private int suggestedQuentity;
	
	@Enumerated(EnumType.STRING)
    private ReorderStatus status;   // PENDING, APPROVED, REJECTED
	
	private LocalDateTime createdAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public int getCurrentStock() {
		return currentStock;
	}

	public void setCurrentStock(int currentStock) {
		this.currentStock = currentStock;
	}

	public int getSuggestedQuentity() {
		return suggestedQuentity;
	}

	public void setSuggestedQuentity(int suggestedQuentity) {
		this.suggestedQuentity = suggestedQuentity;
	}

	public ReorderStatus getStatus() {
		return status;
	}

	public void setStatus(ReorderStatus staatus) {
		this.status = staatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	

}
