package game;

/**
 * Interface for items that can be sold, determining sale success and managing sale price adjustments.
 */
public interface SellableItem {

    /**
     * Gets the name of the item.
     * @return String representing the name of the item
     */
    String getItemName();

    /**
     * Gets the base sale price of the item.
     * @return int representing the sale price
     */
    int getSalePrice();
}
