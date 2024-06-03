package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;
import game.printables.PurchasableItem;

import java.util.Random;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 * Modified By:
 * @author callistacleine
 */
public class MetalSheet extends Scrap implements PurchasableItem
{
    private final int PRICE = 20;
    private static final int DISCOUNT_PRICE = 10;
    private static final double DISCOUNT_PROBABILITY = 0.6;
    /**
     * Default Constructor
     */
    public MetalSheet() {
        super("Metal Sheet", '%', true);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /***
     * Modifiable Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public MetalSheet(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName() {
        return "Metal Sheet";
    }

    public int getPrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? DISCOUNT_PRICE : PRICE;
    }
    /**
     * Deducts the credit from the actor and output weather special conditions
     * are being made to the prices.
     * @param target - actor preforming the action
     * @return boolean represent weather it was successful or not
     */
    @Override
    public boolean attemptPurchase(Actor target) {
        target.addItemToInventory(this);
        return true;
    }
    /**
     * Adds the credit to the actor
     * @param target - actor preforming the action
     * @return boolean represent whether it was successful or not
     */
    @Override
    public boolean attemptSell (Actor target, GameMap map){
        target.removeItemFromInventory(this);
        return true;
    }
    /**
     * Getter for the probability of special event on the price
     * @return integer of probability of special event on the price
     */
    @Override
    public int getProbability() {
        return 0;
    }
    /**
     * Setter to set back to the default price of item
     */
    @Override
    public void setBackOriginalPrice() {
    }
    /**
     * Override method to remove the item from inventory.
     * @param actor The actor.
     */
    @Override
    public void removeItemFromInventory(Actor actor) {
        actor.removeItemFromInventory(this);
    }

}
