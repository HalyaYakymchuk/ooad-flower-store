package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator wrapping an {@link Item} and forwarding price and description calls to it.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        this.item = item;
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription();
    }
}
