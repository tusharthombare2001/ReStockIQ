package com.inventory.restockiq.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory.restockiq.entity.Inventory;
import com.inventory.restockiq.entity.ReorderRequest;
import com.inventory.restockiq.enums.ReorderStatus;
import com.inventory.restockiq.exception.InventoryNotFoundException;
import com.inventory.restockiq.repository.InventoryRepository;
import com.inventory.restockiq.repository.ReorderRequestRepository;

import jakarta.transaction.Transactional;

@Service
public class ReorderService {
	
	private final ReorderRequestRepository reorderRepo;
	private final InventoryRepository inventoryRepo;
	
	
	
	
	public ReorderService(ReorderRequestRepository reorderRepo, InventoryRepository inventoryRepo) {
		this.inventoryRepo = inventoryRepo;
		this.reorderRepo = reorderRepo;
		
	}
	
	@Transactional
	public String aproveReorder(Long reorderId) {
		
		ReorderRequest reorder = reorderRepo.findById(reorderId)
				.orElseThrow(() -> new RuntimeException("Reorder Request Not Found"));
		validatePendingStatus(reorder);

		 
		
		 
		 Inventory inventory = inventoryRepo.findByProductId(reorder.getProductId())
				 .orElseThrow(() -> new InventoryNotFoundException("Inventory Not Found For This Product"));
		addStock(inventory, reorder.getSuggestedQuentity());
		
		
		
		reorder.setStatus(ReorderStatus.APPROVED);

        inventoryRepo.save(inventory);
        reorderRepo.save(reorder);

        return "Reorder approved and stock updated successfully";
	}
	 private void validatePendingStatus(ReorderRequest request) {
//	        if (!"PENDING".equals(request.getStatus())) {
//	            throw new RuntimeException(
//	                    "Reorder already processed with status: " + request.getStatus()
//	            );
		  if (request.getStatus() != ReorderStatus.PENDING) {
		        throw new RuntimeException(
		            "Reorder already processed with status: " + request.getStatus()
		        );
	        }
	    }

	    // 🔹 Business logic method
	    private void addStock(Inventory inventory, int quantity) {
	        inventory.setQuentityAvailable(
	                inventory.getQuentityAvailable() + quantity
	        );
	        inventory.setLastUpdate(LocalDateTime.now());
	    }
	    
	    public List<ReorderRequest> getPendingReorders(){
	    	return reorderRepo.findByStatus(ReorderStatus.PENDING);
	    	
	    }
	    
	    
	    
	    
	    @Transactional
	    public String rejectReorder(Long reorderId) {

	        ReorderRequest reorder = reorderRepo.findById(reorderId)
	                .orElseThrow(() -> new RuntimeException("Reorder Request Not Found"));

	        // ✅ Allow reject ONLY if status is PENDING
	        if (reorder.getStatus() != ReorderStatus.PENDING) {
	            throw new RuntimeException(
	                    "Reorder already processed with status: " + reorder.getStatus()
	            );
	        }

	        // ❌ No inventory update
	        reorder.setStatus(ReorderStatus.REJECTED);

	        reorderRepo.save(reorder);

	        return "Reorder rejected successfully";
	    }
	    
	    
	    
	    public List<ReorderRequest> getReorderHistory() {

	        return reorderRepo.findByStatusInOrderByCreatedAtDesc(
	                List.of(
	                    ReorderStatus.APPROVED,
	                    ReorderStatus.REJECTED
	                )
	        );
	    }
	    
	    

}
