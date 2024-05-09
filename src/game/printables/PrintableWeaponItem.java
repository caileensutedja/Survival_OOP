package game.printables;

import edu.monash.fit2099.engine.weapons.WeaponItem;

/**
 * PrintableWeaponItem abstract class is the base class for all the
 * items that can be printed by the computer terminal and be used to attack
 * @author Kaihong Zheng
 */
public abstract class PrintableWeaponItem extends WeaponItem {

    protected String name;
    protected char dispayChar;

    protected boolean portable;
    private int probability;
    private int price;

    /**
     * Getter for name
     * @return String name of item
     */
    public String getName() {
        return name;
    }

    /**
     * Getter for display character
     * @return display character
     */
    public char getDispayChar() {
        return dispayChar;
    }

    /**
     * Getter for weather item is portable
     * @return boolean weather item is portable
     */
    public boolean isPortable() {
        return portable;
    }

    /**
     * Getter for probability
     * @return int probability
     */
    public int getProbability() {
        return probability;
    }

    /**
     * Getter for price
     * @return credit cost for item
     */
    public int getPrice() {
        return price;
    }

    /**
     * Constructor
     * @param name name of the item
     * @param displayChar display character of item on gameMap
     * @param damage damage of the weapon
     * @param verb action verb
     * @param hitRate accuracy of the weapon
     * @param portable if the item is portable
     * @param probability probability of random events on the price
     * @param price credit cost to print the item from computer terminal
     */
    public PrintableWeaponItem(String name, char displayChar, int damage, String verb, int hitRate, boolean portable, int probability, int price) {
        super(name, displayChar, damage, verb, hitRate);
        this.name = name;
        this.dispayChar = displayChar;
        this.portable = portable;
        this.probability = probability;
        this.price = price;
    }

}
