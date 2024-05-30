package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actors.Status;
import game.printables.PurchasableItem;

//import static game.SellableItem.random;

/**
 * Metal Pipe Object
 *
 * Created by:
 * @author kylepatocs
 */
public class MetalPipe extends WeaponItem implements PurchasableItem
{
    private static final int PRICE = 35;
    private int price;

    /**
     * Default Constructor
     */
    public MetalPipe() {
        super("Metal Pipe", '!', 1, "with metal pipe hits", 20);
        this.addCapability(Status.ATTACK_ENEMY);
        this.price = PRICE;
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

    @Override
    public String getItemName() {
        return "Metal Pipe";
    }

    @Override
    public int getPrice(){
        return PRICE;
    }
    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.price);
        target.addItemToInventory(this);
        return true;
    }
    @Override
    public int getProbability() {
        return 0;
    }
    @Override
    public void setBackOriginalPrice() {
    }

}
