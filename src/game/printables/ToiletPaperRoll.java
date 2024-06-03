package game.printables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

/**
 * ToiletPaperRoll class that inherits Item and implements PurchasableItem
 * Modified By:
 * @author callistacleine
 */
public class ToiletPaperRoll extends Item implements PurchasableItem
{

    public static final String NAME = "Toilet Paper Roll";
    public static final int OVER_SUPPLY_PRICE = 1;
    public static final int ORIGINAL_PRICE = 1;
    private int price;
    private int probability;

    /**
     * Default constructor
     */
    public ToiletPaperRoll()
    {
        super(NAME, 's', true);
        this.probability = 75;
        this.price = ORIGINAL_PRICE;
        this.addCapability(Status.SELLABLE_ITEM);
    }


    /**
     * Modifiable constructor
     *
     * @param name        name of item
     * @param displayChar display character on the game map
     * @param portable    boolean if the object is portable
     * @param probability probability of random events on the price
     * @param price       credit cost to print the item from computer terminal
     */
    public ToiletPaperRoll(String name, char displayChar, boolean portable, int probability, int price)
    {
        super(name, displayChar, portable);
        this.probability = probability;
        this.price = price;
    }


    /**
     * Checks weather special event has occurred caused by the probability
     * and preform the relative action to the prices. Then add the
     * item to inventory and deduct the price if conditions are meet
     *
     * @param target - actor preforming the action
     * @return -boolean weather it was successful or not
     */
    @Override
    public boolean attemptPurchase(Actor target)
    {
        if (random.nextInt(100) <= this.getProbability())
        {
            this.setPrice(OVER_SUPPLY_PRICE);
        }
        target.deductBalance(price);
        target.addItemToInventory(new ToiletPaperRoll());
        return true;
    }

    /**
     * Adds the credit to the actor
     *
     * @param target - actor preforming the action
     * @return boolean represent whether it was successful or not
     */
    @Override
    public boolean attemptSell(Actor target, GameMap map)
    {
        if (random.nextInt(100) < 50)
        {
            target.hurt(target.getAttribute(BaseActorAttributes.HEALTH));
            target.unconscious(target, map);
            return false;
        }
        target.addBalance(price);
        target.removeItemFromInventory(this);
        return true;
    }

    /**
     * Set a newPrice to the current item
     * @param newPrice -  newPrice to be changed
     */
    private void setPrice(int newPrice) {
        this.price = newPrice;
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName() {
        return NAME;
    }

    /**
     * Price of the item
     * @return integer representation of  the price
     */
    @Override
    public int getPrice() {
        return this.price;
    }

    /**
     * Getter for the probability of special event on the price
     * @return integer of probability of special event on the price
     */
    @Override
    public int getProbability() {
        return this.probability;
    }

    /**
     * Setter to set back to the default price of item
     */
    @Override
    public void setBackOriginalPrice() {
        this.price = ORIGINAL_PRICE;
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

