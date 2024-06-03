package game.printables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;


/**
 * Interface to marking purchase and deducting balance from user,
 * as well determine weather purchase was successful or not.
 */
public interface PurchasableItem {

    Random random = new Random();

    /**
     * Deducts the credit from the actor and output weather special conditions
     * are being made to the prices.
     * @param target - actor preforming the action
     * @return boolean represent weather it was successful or not
     */
    boolean attemptPurchase(Actor target);

    /**
     * Adds the credit to the actor or to announce if the actor dies.
     * @param target - actor preforming the action
     * @return boolean represent whether it was successful or not
     */
    boolean attemptSell(Actor target, GameMap map);

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    String getItemName();

    /**
     * Price of the item
     * @return integer representation of  the price
     */
    int getPrice();

    /**
     * Getter for the probability of special event on the price
     * @return integer of probability of special event on the price
     */
    int getProbability();

    /**
     * Setter to set back to the default price of item
     */
    void setBackOriginalPrice();

    /**
     * Method to remove the items itself from the inventory.
     * @param actor The actor.
     */
    void removeItemFromInventory(Actor actor);
}
