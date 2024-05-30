package game.items.scraps;
import edu.monash.fit2099.engine.actors.Actor;
import game.SellableItem;
import game.actors.Player;
import game.actors.Status;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 * Modified By:
 */
public class LargeBolt extends Scrap implements SellableItem
{
    private final int PRICE = 25;

    /**
     * Default Constructor
     */
    public LargeBolt()
    {
        super("Large Bolt", '+', true);
        this.addCapability(Status.SELLABLE_ITEM);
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
    public int getSalePrice()
    {
        return PRICE;
    }
}
