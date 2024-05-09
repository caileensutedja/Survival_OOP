package game.printables.printableItems;
import game.grounds.computer.ComputerTerminalCreatable;
import game.actors.Status;
import game.printables.PrintableWeaponItem;

/**
 * DragonSlayerSword concrete class that inherits PrintableWeaponItem and implements ComputerTerminalCreatable
 */
public class DragonSlayerSword extends PrintableWeaponItem implements ComputerTerminalCreatable {
    public static final String NAME = "Dragon Slayer Sword";

    /**
     * Default constructor
     */
    public DragonSlayerSword(){
        super(NAME, 'x', 50, "attacks", 75, true, 50, 100);
        this.addCapability(Status.ATTACK_ENEMY);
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
        super(name, displayChar, damage, verb, hitRate, portable, probability, price);
        if (ableToUseAsWeapon = true) {
            this.addCapability(Status.ATTACK_ENEMY);
        }
    }

}
