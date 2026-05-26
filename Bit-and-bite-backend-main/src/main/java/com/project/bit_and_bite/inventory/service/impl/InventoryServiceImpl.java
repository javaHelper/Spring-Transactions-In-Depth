package com.project.bit_and_bite.inventory.service.impl;

import com.project.bit_and_bite.inventory.exception.OutOfStockException;
import com.project.bit_and_bite.inventory.service.InventoryService;
import com.project.bit_and_bite.order.payload.CheckoutItemPayload;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void checkAvailabilityAndReserve(UUID orderUuid, List<CheckoutItemPayload> items) {
        for (CheckoutItemPayload item : items) {
            int availableQuantity = this.getAvailableQuantity(item.productId());
            if (item.quantity() > availableQuantity) {
                throw new OutOfStockException();
            }

            reserve(orderUuid, item.productId(), item.quantity());
        }
    }

    @Override
    public void releaseProduct(UUID uuid) {
        // Fetch all products reserved by order = uuid

        // Release the products
        System.out.println("Released all the products reserved by order " + uuid);
    }

    //    @Transactional(propagation = Propagation.REQUIRES_NEW)
    private void reserve(UUID orderUuid, long productId, int quantity) {
        // Assume we submit this call to DB
        System.out.printf("Successfully reserved %d units of the product with Id %d for order %s. \n", quantity, productId, orderUuid);
    }

    private int getAvailableQuantity(long productId) {
        // Assume we are fetching the value from DB
        return 10;
    }

}
