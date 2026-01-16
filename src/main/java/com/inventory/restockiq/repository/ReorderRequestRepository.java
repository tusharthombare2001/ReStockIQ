package com.inventory.restockiq.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.restockiq.entity.Product;
import com.inventory.restockiq.entity.ReorderRequest;
import com.inventory.restockiq.enums.ReorderStatus;

public interface ReorderRequestRepository extends JpaRepository<ReorderRequest, Long> {
	List<ReorderRequest> findByStatus(ReorderStatus status);
	 List<ReorderRequest> findByStatusInOrderByCreatedAtDesc(
	            List<ReorderStatus> statuses
	    );
	 
	 boolean existsByProductIdAndStatus(Long productId, ReorderStatus status);

}
