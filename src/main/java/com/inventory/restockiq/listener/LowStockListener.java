package com.inventory.restockiq.listener;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.inventory.restockiq.entity.ReorderRequest;
import com.inventory.restockiq.enums.ReorderStatus;
import com.inventory.restockiq.event.LowStockEvent;
import com.inventory.restockiq.repository.ReorderRequestRepository;

@Component
public class LowStockListener {

    private static final Logger log =
            LoggerFactory.getLogger(LowStockListener.class);

    private static final int IDEAL_STOCK = 20;

    private final ReorderRequestRepository reorderRepo;

    public LowStockListener(ReorderRequestRepository reorderRepo) {
        this.reorderRepo = reorderRepo;
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleLowStock(LowStockEvent event) {

        int suggestedQty = IDEAL_STOCK - event.getRemainingStock();
        
        if (suggestedQty <= 0) {
            log.info("Stock sufficient, no reorder needed for product {}", event.getProductId());
            return;
        }

        ReorderRequest request = new ReorderRequest();
        request.setProductId(event.getProductId());
        request.setCurrentStock(event.getRemainingStock());
        request.setSuggestedQuentity(suggestedQty);
        request.setStatus(ReorderStatus.PENDING);
        request.setCreatedAt(LocalDateTime.now());

        reorderRepo.save(request);

        log.warn(
          "LOW STOCK → ProductId={}, Stock={}, SuggestedReorder={}",
          event.getProductId(),
          event.getRemainingStock(),
          suggestedQty
        );
    }

}
