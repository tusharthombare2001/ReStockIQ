package com.inventory.restockiq.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.restockiq.entity.ReorderRequest;
import com.inventory.restockiq.service.ReorderService;

@RestController
@RequestMapping
public class ReorderController {
	

    private final ReorderService reorderService;

    public ReorderController(ReorderService reorderService) {
        this.reorderService = reorderService;
    }

    // ✅ Admin approves reorder
    @PutMapping("/{reorderId}/approve")
    public ResponseEntity<String> approveReorder(
            @PathVariable Long reorderId) {

        String response = reorderService.aproveReorder(reorderId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<ReorderRequest>> getPendingReorders(){
    	return ResponseEntity.ok(reorderService.getPendingReorders());
    }
    
    
    @PutMapping("/{reorderId}/reject")
    public ResponseEntity<String> rejectReorder(
            @PathVariable Long reorderId) {

        String response = reorderService.rejectReorder(reorderId);
        return ResponseEntity.ok(response);
    }
    
    
    
    @GetMapping("/history")
    public ResponseEntity<List<ReorderRequest>> getReorderHistory() {

        return ResponseEntity.ok(
                reorderService.getReorderHistory()
        );
    }

}
