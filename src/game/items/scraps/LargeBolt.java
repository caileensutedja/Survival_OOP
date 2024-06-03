package game.items.scraps;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;
import game.printables.PurchasableItem;

/**
 * Large Bolt Class
 * Created By:
 * @author kylepatocs
 * Modified By:
 * @author callistacleine
 */
public class LargeBolt extends Scrap implements PurchasableItem
{
    private final int PRICE = 25;

    /**
     * Default Constructor
     */
    public LargeBolt()
    {
        super("Large Bolt", '+', true);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /***
     * Modifiable Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public LargeBolt(String name, char displayChar, boolean portable)
    {
        super(name, displayChar, portable);
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName()
    {
        return "Large Bolt";
    }
    /**
     * Price of the item
     * @return integer representation of  the price
     */
    @Override
    public int getPrice()
    {
        return PRICE;
    }
    /**
     * Deducts the credit from the actor and output weather special conditions
     * are being made to the prices.
     * @param target - actor preforming the action
     * @return boolean represent weather it was successful or not
     */
    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(PRICE);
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
