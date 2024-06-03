package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actors.Status;
import game.printables.PurchasableItem;

//import static game.SellableItem.random;

/**
 * Metal Pipe Object
 *
 * Created by:
 * @author kylepatocs
 * Modified By:
 * @author callistacleine
 */
public class MetalPipe extends WeaponItem implements PurchasableItem
{
    private static final int PRICE = 35;

    /**
     * Default Constructor
     */
    public MetalPipe() {
        super("Metal Pipe", '!', 1, "with metal pipe hits", 20);
        this.addCapability(Status.ATTACK_ENEMY);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /***
     * Modifiable constructor
     * @param name name of the metal pipe
     * @param displayChar the metal pipes display character
     * @param damage how much damage does the metal pipe do
     * @param verb the verb shown in the outcome of a successful attack
     * @param hitRate the int probability of a successful hit
     * @param ableToUseAsWeapon is the metal pipe able to be used as a weapon?
     */
    public MetalPipe(String name, char displayChar, int damage, String verb, int hitRate, boolean ableToUseAsWeapon) {
        super(name, displayChar, damage, verb, hitRate);
        this.addCapability(Status.SELLABLE_ITEM);
        if (ableToUseAsWeapon = true) {
            this.addCapability(Status.ATTACK_ENEMY);
        }
    }

    /**
     * Getter for name of the item
     * @return String name of the item
     */
    @Override
    public String getItemName() {
        return "Metal Pipe";
    }

    /**
     * Price of the item
     * @return integer representation of  the price
     */
    @Override
    public int getPrice(){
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
