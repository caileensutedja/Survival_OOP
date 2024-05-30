package game.items.scraps;
import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Status;
import game.printables.PurchasableItem;

/**
 * Large Bolt Class
 * Created By:
 * @author kylepatocs
 * Modified By:
 * @CallistaCleine
 */
public class LargeBolt extends Scrap implements PurchasableItem
{
    private final int PRICE = 25;
    private int price;

    /**
     * Default Constructor
     */
    public LargeBolt()
    {
        super("Large Bolt", '+', true);
        this.addCapability(Status.SELLABLE_ITEM);
        this.price = PRICE;
    }

    /***
     * Modifiable Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public LargeBolt(String name, char displayChar, boolean portable)
    {
        super(name, displayChar, portable);
    }

    @Override
    public String getItemName()
    {
        return "Large Bolt";
    }

    @Override
    public int getPrice()
    {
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
