package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ConsumeItemAction;
import game.actors.Status;
import game.printables.PurchasableItem;

import java.util.Random;

import static game.spawners.Spawnable.random;

/**
 * JarOfPickles class that extends Food.
 *
 * Created By:
 * @author caileensutedja
 * Modified By:
 * @author kylepatocs
 * @author callistacleine
 */
public class JarOfPickles extends Food implements PurchasableItem
{

    private static int CHANCE = 50;
    private final int PRICE = 25;
    private static final int DOUBLE_PRICE = 50;
    private static final double DISCOUNT_PROBABILITY = 0.5;

    /**
     * Constructor class for Jar of pickles.
     */
    public JarOfPickles() {
        super("Jar of Pickles", 'n', true, 1);
        this.addCapability(Status.POTENTIALLY_EXPIRED);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /**
     * Allowable actions class to add the actions.
     *
     * @param actor the actor that owns the item
     * @return The actions.
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction;
        if (random.nextInt(0, 100) <= CHANCE) {
            consumeItemAction = new ConsumeItemAction(actor, this, getHealthRestore());
        } else {
            consumeItemAction = new ConsumeItemAction(actor, this, -1);
        }
        actions.add(consumeItemAction);
        return actions;
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName() {
        return "Jar Of Pickles";
    }

    /**
     * Price of the item
     * @return integer representation of  the price
     */
    @Override
    public int getPrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? DOUBLE_PRICE : PRICE;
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
    public boolean attemptSell (Actor target,  GameMap map){
        //target.removeItemFromInventory(this);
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
