package game.printables.printableItems;

import game.grounds.computer.ComputerTerminalCreatable;
import game.printables.PrintableUselessItem;

/**
 * ToiletPaperRoll class that inherits PrintableUselessItem and implements ComputerTerminalCreatable
 */
public class ToiletPaperRoll extends PrintableUselessItem implements ComputerTerminalCreatable {

    public static final String NAME = "Toilet Paper Roll";
    public static final int OVER_SUPPLY_PRICE = 1;

    /**
     * Default constructor
     */
    public ToiletPaperRoll(){
        super(NAME, 's' , true, 75, 5);
    }

    /**
     * Modifiable constructor
     * @param name name of item
     * @param displayChar display character on the game map
     * @param portable boolean if the object is portable
     * @param probability probability of random events on the price
     * @param price credit cost to print the item from computer terminal
     */
    public ToiletPaperRoll(String name, char displayChar, boolean portable, int probability, int price) {
        super(name, displayChar, portable, probability, price);
    }
}
