package game.printables.printableItems;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * ToiletPaperRoll class that inherits PrintableUselessItem
 */
public class ToiletPaperRoll extends Item implements PurchasableItem {

    public static final String NAME = "Toilet Paper Roll";
    public static final int OVER_SUPPLY_PRICE = 1;

    public static final int ORIGINAL_PRICE  = 5;

    private int price;
    private int probability;

    /**
     * Default constructor
     */
    public ToiletPaperRoll(){
        super(NAME, 's' , true);
        this.probability = 75;
        this.price = ORIGINAL_PRICE;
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
        super(name, displayChar, portable);
        this.probability = probability;
        this.price = price;
    }


    @Override
    public boolean attemptPurchase(Actor target) {
        if (random.nextInt(100) <= this.getProbability()) {
            this.setPrice(OVER_SUPPLY_PRICE);
        }
        target.deductBalance(price);
        target.addItemToInventory(new ToiletPaperRoll());
        return true;
    }

    private void setPrice(int newPrice) {
        this.price = newPrice;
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
