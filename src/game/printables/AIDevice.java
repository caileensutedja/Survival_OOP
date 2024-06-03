package game.printables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenAction;
import game.monologues.MonologueAiDevice;
import game.monologues.MonologueCapable;

/**
 * AIDevice that extends Item and implements PurchasableItem and MonologueCapable.
 * Created by:
 * @author caileensutedja
 * @author Rafieissleeping
 */

public class AIDevice extends Item implements PurchasableItem, MonologueCapable
{
    private final int PRICE = 50;
    private final int PROBABILITY = 100;
    private int tickSinceLastPayment;
    private int price;

    /**
     * Default constructor for AIDevice
     */
    public AIDevice() {
        super("Astley", 'z', true);
        this.price = PRICE;
        this.tickSinceLastPayment = 0;
    }

    /**
     * Optional alternate constructor for AIDevice
     */

    public AIDevice(String name, char displayChar, boolean portable, int tickSinceLastPayment, int price)
    {
        super(name, displayChar, portable);
        this.tickSinceLastPayment = tickSinceLastPayment;
        this.price = price;
    }

    /**
     * Override method to attempt purchase.
     * @param target - actor preforming the action of purchasing
     * @return boolean if purchase was made
     */
    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.price);
        target.addItemToInventory(new AIDevice());
        return true;
    }

    /**
     * Deducts the credit from the actor and output weather special conditions
     * are being made to the prices.
     * @param target - actor preforming the action
     * @return boolean represent weather it was successful or not
     */
    @Override
    public boolean attemptSell(Actor target, GameMap map)
    {
        // This item cannot be sold under any circumstances.
        return false;
    }

    /**
     * Override method to get the AIDevice name.
     * @return AIDevice name which is Astley
     */
    @Override
    public String getItemName() {
        return super.toString();
    }

    /**
     * Override method to get price of AIDevice
     * @return price of AIDevice
     */
    @Override
    public int getPrice() {
        return this.price;
    }

    /**
     * Override method to get probability of purchasing this AIDevice.
     * @return probability of purchasing AIDevice which is 100.
     */
    @Override
    public int getProbability() {
        return PROBABILITY;
    }

    /**
     * Override method to set back the original price.
     */
    @Override
    public void setBackOriginalPrice() {
        this.price = PRICE;
    }

    @Override
    public void removeItemFromInventory(Actor actor)
    {
        actor.removeItemFromInventory(this);
    }

    /**
     * Override method for the tick to keep track of the number of ticks during the game for the subscription fee.
     * @param currentLocation The location of the actor carrying this Item.
     * @param actor The actor carrying this Item.
     */
    @Override
    public void tick(Location currentLocation, Actor actor)
    {
        if (actor.getItemInventory().contains(this)){
            tickSinceLastPayment++;
            if (tickSinceLastPayment >= 5){
                if(actor.getBalance() > 0){
                    actor.deductBalance(1);
                    tickSinceLastPayment = 0;
                    System.out.println("You have resumed subscription to " + getItemName());
                }else {
                    System.out.println("Not enough credit for " + getItemName() +" subscription fee.");
                }
            }
        }
    }

    /**
     * Override method to get the monologue.
     * @param actor The actor.
     * @return the monologue.
     */
    @Override
    public String getMonologue(Actor actor)
    {
        return MonologueAiDevice.getMonologue(actor);
    }

    /**
     * Override method for allowableActions to add the ListenAction() option if in player's inventory.
     * @param owner the actor that owns the item
     * @return list of actions
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        if (owner.getBalance() > 0) {
            actions.add(new ListenAction(this, getItemName()));
        } else {
            System.out.println("Not enough credit to listen to " + getItemName() + ".");
        }
        return actions;
    }
}
