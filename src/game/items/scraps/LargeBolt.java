package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import game.SellableItem;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 */
public class LargeBolt extends Scrap implements SellableItem
{
    private int price = 25;
    /**
     * Default Constructor
     */
    public LargeBolt() {
        super("Large Bolt", '+', true);
    }

    /***
     * Modifiable Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public LargeBolt(String name, char displayChar, boolean portable) {
    super(name, displayChar, portable);
    }
    @Override
    public boolean attemptSale(Actor actor) {
        int finalPrice = applyDiscount();
        actor.addBalance(finalPrice);
        actor.removeItemFromInventory(this);
        return true;
    }

    private int applyDiscount() {
        if (random.nextDouble() < 0.6) {
            return 10;  // Apply a discount
        }
        return price;
    }

    @Override
    public String getItemName() {
        return "Metal Sheet";
    }

    @Override
    public int getSalePrice() {
        return price;
    }

    @Override
    public void resetPriceAdjustments() {
        // This item's price might not need resetting if handled per sale instance
    }
}
