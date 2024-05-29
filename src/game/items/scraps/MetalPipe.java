package game.items.scraps;

import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.SellableItem;
import game.actors.Status;

//import static game.SellableItem.random;

/**
 * Metal Pipe Object
 *
 * Created by:
 * @author kylepatocs
 */
public class MetalPipe extends WeaponItem implements SellableItem {
    private static final int PRICE = 35;

    /**
     * Default Constructor
     */
    public MetalPipe() {
        super("Metal Pipe", '!', 1, "with metal pipe hits", 20);
        this.addCapability(Status.ATTACK_ENEMY);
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
    public int getSalePrice(){
        return PRICE;
    }

}
