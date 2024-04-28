package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.SmallFruit;

/**
 * Sapling State of the Inheritree
 *
 * Created By:
 * @author kylepatocs
 */

public class InheritreeSapling extends Inheritree{
    private final int spawnOdds = 30;
    private final char displayCharacter = 't';
    private final int fullyGrownAge = 5;

    /**
     * Default Constructor
     */

    public InheritreeSapling() {
        super('t', new SmallFruit());
    }
    /**
     * Modifiable Constructor
     * @param DisplayChar display character to be shown on the map
     * @param dropableItem the Item that is dropped by the inheritree
     */

    public InheritreeSapling(char DisplayChar, Item dropableItem) {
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
        if (super.getAge() == fullyGrownAge) {
            inheritreeGrow(location);
        }

    }

    /**
     * Turns the inheritree from a sapling to a mature tree
     * @param location
     */

    public void inheritreeGrow(Location location) {
        location.setGround(new InheritreeMature());

    }
}
