package game.printables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;

/**
 * Theseus that extends item and implments PurchasbleItem
 * this item has the ability to teleport to random position within the
 * map when it is placed down on the floor where actor is standning
 * Modified By:
 * @author callistacleine
 */
public class Theseus extends Item implements PurchasableItem {

    public static final String NAME = "Theseus";
    private int price;
    private int probability;

    /**
     * Default constructor
     */
    public Theseus(){
        super(NAME, '^', true);
        this.price = 100;
        this.probability = 0;
    }

    /**
     * Checks weather special event has occurred caused by the probability
     * and preform the relative action to the prices. Then add the
     * item to inventory and deduct the price if conditions are meet
     * @param target - actor preforming the action
     * @return -boolean weather it was successful or not
     */
    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.getPrice());
        target.addItemToInventory(new Theseus());
        return true;
    }
    /**
     * Deducts the credit from the actor and output weather special conditions
     * are being made to the prices.
     * @param target - actor preforming the action
     * @return boolean represent weather it was successful or not
     */
    @Override
    public boolean attemptSell(Actor target, GameMap map) {
        // This item cannot be sold under any circumstances.
        return false;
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
    }

    /**
     * Actions that it is able to be preformed
     * @param location
     * @return ActionList that the actor can preform
     */
    public ActionList allowableActions(Location location){
        ActionList actions = new ActionList();
        actions.add(new TeleportAction(this));
        return actions;
    }
    @Override
    public void removeItemFromInventory(Actor actor) {
        actor.removeItemFromInventory(this);
    }
}
