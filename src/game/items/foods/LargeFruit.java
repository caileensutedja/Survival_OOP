package game.items.foods;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Status;
import game.printables.PurchasableItem;

/**
 * LargeFruit object
 *
 * Created by:
 * @author kylepatocs
 */
public class LargeFruit extends Food implements PurchasableItem
{
    private final int PRICE = 30;
    private int price;
    /**
     * Default Constructor
     */
    public LargeFruit() {
        super("Large Fruit", 'O', true, 2);
    }

    /**
     * Modifiable Constructor
     * @param name name of fruit
     * @param displayChar fruits display character
     * @param portability is the fruit portable
     * @param healthRestore health amount that is restored upon eating
     * @param consumable is the fruit consumable
     */
    public LargeFruit(String name, char displayChar, boolean portability, int healthRestore, boolean consumable) {
        super(name, displayChar, portability, healthRestore);
        this.addCapability(Status.SELLABLE_ITEM);
        this.price = PRICE;
    }

    @Override
    public String getItemName() {
        return "Large Fruit";
    }

    @Override
    public int getPrice() {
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
