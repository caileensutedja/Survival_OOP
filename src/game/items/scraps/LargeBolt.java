package game.items.scraps;

/**
 * Large Bolt Class
 *
 * Created By:
 * @author kylepatocs
 */
public class LargeBolt extends Scrap{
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
}
