package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AddCreditAction;
import game.actors.Status;
import game.printables.PurchasableItem;

import java.util.Random;


/**
 * PotOfGold class to represent the item.
 *
 * Created By:
 * @author caileensutedja
 * Modified By:
 * @author callistacleine
 */
public class PotOfGold extends Scrap implements PurchasableItem
{
    private static int CREDIT = 10;
    private final int PRICE = 500;
    private static final double DISCOUNT_PROBABILITY = 0.25;

    /**
     * Constructor for Pot of Gold.
     */
    public PotOfGold() {
        super("Pot of Gold", '$', true);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /**
     * Allowable actions list to add an action for any actor that owns this item.
     * @param owner the actor that owns the item
     * @return The actions.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new AddCreditAction(this, CREDIT, "takes out", "gold"));
        return actions;
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName() {
        return "Pot Of Gold";
    }
    /**
     * Price of the item
     * @return integer representation of  the price
     */
    @Override
    public int getPrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? 0 : PRICE;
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
