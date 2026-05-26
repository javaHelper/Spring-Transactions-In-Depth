package com.project.bit_and_bite.inventory.service;

import com.project.bit_and_bite.order.payload.CheckoutItemPayload;
import java.util.List;
import java.util.UUID;

public interface InventoryService {

    void checkAvailabilityAndReserve(UUID orderUuid, List<CheckoutItemPayload> items);

    void releaseProduct(UUID uuid);
}
