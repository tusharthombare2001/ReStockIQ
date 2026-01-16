package com.inventory.restockiq.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.restockiq.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
	Optional<Inventory> findByProductId(Long productId);
	 List<Inventory> findByQuentityAvailableLessThanEqual(int reorderLevel);
}
