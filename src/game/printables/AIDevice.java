package game.printables;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenAction;

/**
 * AIDevice that extends Item and implements PurchasableItem.
 * @author caileensutedja
 */
public class AIDevice extends Item implements PurchasableItem {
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
     * Override method to get the AIDevice name.
     * @return AIDevice name which is Astley
     */
    @Override
    public String getItemName() {
        return "Astley";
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
     * Override method to set back original price.
     */
    @Override
    public void setBackOriginalPrice() {
        this.price = PRICE;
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
                }else {
                    System.out.println("Not enough credit for AI Device subscription fee.");
                }
            }
        }
    }

    /**
     * Override method for allowableActions to add the ListenAction() option if in player's inventory.
     * @param owner the actor that owns the item
     * @return list of actions
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        Action consumeItemAction = new ListenAction(this);
        actions.add(consumeItemAction);
        return actions;
    }
}
