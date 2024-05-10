package game.printables.printableItems;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actors.Status;

/**
 * DragonSlayerSword concrete class that inherits PrintableWeaponItem
 * @author Kaihong Zheng
 */
public class DragonSlayerSword extends WeaponItem implements PurchasableItem{
    public static final String NAME = "Dragon Slayer Sword";

    private int price;
    private int probability;

    public static final int ORIGINAL_PRICE  = 100;

    /**
     * Default constructor
     */
    public DragonSlayerSword(){
        super(NAME, 'x', 50, "attacks", 75);
        this.addCapability(Status.ATTACK_ENEMY);
        this.price = 100;
        this.probability = 50;
    }


    /***
     * Modifiable constructor
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param damage damage amount for Dragon Slayer Sword
     * @param verb the verb output for attack
     * @param hitRate probability of successful hit
     * @param portable true if and only if the Item can be picked up
     * @param probability probability of price change/ unsuccessful transaction
     * @param price credit that the Item cost to print
     */
    public DragonSlayerSword(String name, char displayChar, int damage, String verb, int hitRate, boolean portable, int probability, int price, boolean ableToUseAsWeapon) {
        super(name, displayChar, damage, verb, hitRate);
        if (ableToUseAsWeapon = true) {
            this.addCapability(Status.ATTACK_ENEMY);
        }
        this.price = price;
        this.probability = probability;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        if( random.nextInt(0,100) <= this.getProbability()){
            target.deductBalance(this.getPrice());
            return false;
        }
        target.deductBalance(this.getPrice());
        target.addItemToInventory(new DragonSlayerSword());
        return true;
    }

    @Override
    public String getItemName() {
        return NAME;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getProbability() {
        return this.probability;
    }

    @Override
    public void setBackOriginalPrice() {
        this.price = ORIGINAL_PRICE;
    }
}
