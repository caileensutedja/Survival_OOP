package game;

import edu.monash.fit2099.engine.actors.Actor;
import java.util.Random;

/**
 * Interface for items that can be sold, determining sale success and managing sale price adjustments.
 */
public interface SellableItem {
//    Random random = new Random();

//    /**
//     * Attempts to sell the item, potentially adjusting the sale price based on special conditions.
//     * @param actor Actor selling the item
//     * @return boolean indicating whether the sale was successful
//     */
//    boolean attemptSale(Actor actor);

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

//    /**
//     * Applies any special conditions to adjust the price dynamically during a sale.
//     * @return int representing any adjustments to the price
//     */
//    int applySpecialConditions();
//
//    /**
//     * Resets the price adjustments to the default, if any special conditions were previously applied.
//     */
//    void resetPriceAdjustments();
}
