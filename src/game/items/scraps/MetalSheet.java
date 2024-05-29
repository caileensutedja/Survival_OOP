package game.items.scraps;

import game.SellableItem;
import game.actors.Status;

import java.util.Random;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 */
public class MetalSheet extends Scrap implements SellableItem {
    private final int PRICE = 20;
    private static final int DISCOUNT_PRICE = 10;
    private static final double DISCOUNT_PROBABILITY = 0.6;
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
    }

    @Override
    public String getItemName() {
        return "Metal Sheet";
    }

    public int getSalePrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? DISCOUNT_PRICE : PRICE;
    }

}
