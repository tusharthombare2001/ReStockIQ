package com.inventory.restockiq.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.restockiq.dto.LowStockResponse;
import com.inventory.restockiq.entity.Inventory;
import com.inventory.restockiq.entity.Product;
import com.inventory.restockiq.entity.ReorderRequest;
import com.inventory.restockiq.enums.ReorderStatus;
import com.inventory.restockiq.exception.InventoryNotFoundException;
import com.inventory.restockiq.repository.InventoryRepository;
import com.inventory.restockiq.repository.ProductRepository;
import com.inventory.restockiq.repository.ReorderRequestRepository;

@Service
public class InventoryService {
	private final ProductRepository productRepository;
	private final InventoryRepository inventoryRepository;
	private final ApplicationEventPublisher eventPublisher;
	private final ReorderRequestRepository reoderRepository;
	
	public InventoryService (ProductRepository productRepository, InventoryRepository inventoryRepository, ApplicationEventPublisher eventPublisher, ReorderRequestRepository reoderRepository) {
		this.productRepository = productRepository;
		this.inventoryRepository =  inventoryRepository;
		 this.eventPublisher = eventPublisher; 
		 this.reoderRepository = reoderRepository;
	}
	
	public Inventory createInventory(long productId, int initialQuantity,  int reorderLevel,
            int reorderQuantity) {
		if(initialQuantity < 0) {
			throw new IllegalArgumentException("Initial Quentity Cannot Be Negetive");
		}
		if (reorderLevel <= 0 || reorderQuantity <= 0) {
		    throw new IllegalArgumentException(
		        "Reorder level and quantity must be greater than zero");
		}
		
		Product product = productRepository.findById(productId) 
				.orElseThrow(() -> new RuntimeException("Product Not Found"));
		
		Inventory inventory = new Inventory();
		inventory.setProduct(product);
		inventory.setQuentityAvailable(initialQuantity);
		inventory.setLastUpdate(LocalDateTime.now());
		 inventory.setReorderLevel(reorderLevel);
		    inventory.setReorderQuantity(reorderQuantity);
		
		  return inventoryRepository.save(inventory);
		
	}
	@Transactional
	public Inventory sellProduct(Long productId, int quentityToSell) {
		Inventory inventory = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new InventoryNotFoundException("inventory Not found For Product" + productId)
						);

	if(quentityToSell <= 0) {
		throw new IllegalArgumentException("Sell Quentity Must Be Greater Than Zero");
	}
	
	
    if (inventory.getQuentityAvailable() < quentityToSell) {
        throw new InsufficientStockException(
            "Not enough stock available. Current stock: "
            + inventory.getQuentityAvailable());
    }
	
	
	
	
	
	
	 // 4️⃣ Reduce stock (CORE LOGIC)
    int remainingStock = inventory.getQuentityAvailable() - quentityToSell;
    inventory.setQuentityAvailable(remainingStock);


 // AUTO-REORDER (NEW)
    if (remainingStock <= inventory.getReorderLevel()) {

        boolean alreadyExists =
        		reoderRepository.existsByProductIdAndStatus(
        		        productId,
        		        ReorderStatus.PENDING
        		);


        if (!alreadyExists) {
        	ReorderRequest reorder = new ReorderRequest();
        	reorder.setProductId(inventory.getProduct().getId());
        	reorder.setCurrentStock(remainingStock);
        	reorder.setSuggestedQuentity(inventory.getReorderQuantity());
        	reorder.setStatus(ReorderStatus.PENDING);
        	reorder.setCreatedAt(LocalDateTime.now());

        	reoderRepository.save(reorder);
        }
    }
    inventory.setLastUpdate(LocalDateTime.now());
    return inventoryRepository.save(inventory);
	}
	
	
	public List<LowStockResponse> getLowStockReport() {

	    List<Inventory> inventories = inventoryRepository.findAll();

	    return inventories.stream()
	            .filter(inv -> inv.getQuentityAvailable() <= inv.getReorderLevel())
	            .map(inv -> new LowStockResponse(
	                    inv.getProduct().getId(),
	                    inv.getQuentityAvailable(),
	                    inv.getReorderLevel()
	            ))
	            .toList();
	}
	
	
		
	
	
}
