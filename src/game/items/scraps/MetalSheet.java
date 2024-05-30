package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Status;
import game.printables.PurchasableItem;

import java.util.Random;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 */
public class MetalSheet extends Scrap implements PurchasableItem
{
    private final int PRICE = 20;
    private static final int DISCOUNT_PRICE = 10;
    private static final double DISCOUNT_PROBABILITY = 0.6;
    private int price;
    /**
     * Default Constructor
     */
    public MetalSheet() {
        super("Metal Sheet", '%', true);
    }

    /***
     * Modifiable Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public MetalSheet(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.addCapability(Status.SELLABLE_ITEM);
        this.price = PRICE;
    }

    @Override
    public String getItemName() {
        return "Metal Sheet";
    }

    public int getPrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? DISCOUNT_PRICE : PRICE;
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
