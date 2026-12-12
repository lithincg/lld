package vendingmachine;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Inventory {

    private final Map<String, ItemSlot> slots = new ConcurrentHashMap<>();

    public void addItem(String itemId, String name, int price, int initialQty) {
        if (slots.containsKey(itemId)) {
            throw new IllegalArgumentException("Item ID already exists: " + itemId);
        }
        slots.put(itemId, new ItemSlot(new Item(price,itemId, name), initialQty));
    }

    public void refill(String itemId, int qty) {
        ItemSlot slot = getSlotOrThrow(itemId);
        synchronized (slot) {
            slot.addQuantity(qty);
        }
    }

    public boolean dispense(String itemId, int qty) {
        ItemSlot slot = slots.get(itemId);
        if (slot == null) return false;

        synchronized (slot) {
            return slot.deductQuantity(qty);
        }
    }

    public boolean isItemAvailable(String itemId, int requestedQty) {
        ItemSlot slot = slots.get(itemId);
        return slot != null && slot.getQuantity() >= requestedQty;
    }

    public Item getItem(String itemId) {
        return getSlotOrThrow(itemId).getItem();
    }

    public Collection<ItemSlot> getAllSlots() {
        return Collections.unmodifiableCollection(slots.values());
    }

    private ItemSlot getSlotOrThrow(String itemId) {
        ItemSlot slot = slots.get(itemId);
        if (slot == null) {
            throw new IllegalArgumentException("Invalid item ID: " + itemId);
        }
        return slot;
    }
}