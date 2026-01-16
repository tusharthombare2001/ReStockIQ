package com.inventory.restockiq.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.restockiq.dto.LowStockResponse;
import com.inventory.restockiq.dto.SellRequest;
import com.inventory.restockiq.entity.Inventory;
import com.inventory.restockiq.service.InventoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

	
	private final InventoryService inventoryService;
	public InventoryController(InventoryService inventoryService) {
		this.inventoryService = inventoryService;
	}
	//  http://localhost:8080/inventory/init?productId=1&quentity=20
	//for updating stock
	
	@PostMapping("/init")
	public ResponseEntity<Inventory> initInventory(@RequestParam Long productId, @RequestParam int quentity){
		Inventory inventory = inventoryService.createInventory(productId, quentity, quentity, quentity);//here is an problem solve after it 
		
		return ResponseEntity.ok(inventory);
	}
	
	
	//for product to sell
	
	@PostMapping("/sell")
	public ResponseEntity<Inventory> sellProduct(@Valid @RequestBody SellRequest request){
		
		Inventory updateInventory = inventoryService.sellProduct(request.getProductId(), request.getQuentityToSell());
		
		return ResponseEntity.ok(updateInventory);
	}
	
	
	   @GetMapping("/low-stock")
	    public List<LowStockResponse> getLowStockReport() {
	        return inventoryService.getLowStockReport();
	    }
}
