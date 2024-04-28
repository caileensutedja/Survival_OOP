package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.LargeFruit;

/**
 * Mature State of the Inheritree
 *
 * Created by:
 * @author kylepatocs
 */

public class InheritreeMature extends Inheritree{
    private final int spawnOdds = 20;
    private final char displayCharacter = 'T';

    /**
     * Default Constructor.
     *
     */
    public InheritreeMature() {
        super('T', new LargeFruit());
    }

    /**
     * Modifiable Constructor
     * @param DisplayChar display character to be shown on the map
     * @param dropableItem the Item that is dropped by the inheritree
     */

    public InheritreeMature(char DisplayChar, Item dropableItem) {
        super(DisplayChar, dropableItem);
    }

    /**
     * The status of the tree at every game turn
     * This code runs each game turn
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        spawnSurroundingItems(location, spawnOdds, dropableItem);

    }
}
