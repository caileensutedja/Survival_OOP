package game.items.scraps;

import edu.monash.fit2099.engine.items.Item;

/**
 * Ordinary Scrap Class
 *
 * Created By:
 * @author kylepatocs
 */
public abstract class Scrap extends Item  {
    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Scrap(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }
}
