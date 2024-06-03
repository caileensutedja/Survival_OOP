package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.LargeFruit;

import java.util.ArrayList;
import java.util.List;

/**
 * Mature State of the Inheritree
 *
 * Created by:
 * @author kylepatocs
 */

public class InheritreeMature extends Inheritree implements ItemSpawnable{
    private final int spawnOdds = 20;
    private final char displayCharacter = 'T';

    /**
     * Default Constructor.
     *
     */
    public InheritreeMature() {
        super('T', new LargeFruit(), new ArrayList<InheritreeGrowthStage>());
    }

    /**
     * Modifiable Constructor
     * @param displayChar display character to be shown on the map
     * @param dropableItem the Item that is dropped by the inheritree
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */

    public InheritreeMature(char displayChar, Item dropableItem, List<InheritreeGrowthStage> growthStages) {
        super(displayChar, dropableItem, growthStages);
    }

    /**
     * The status of the tree at every game turn
     * This code runs each game turn
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        spawnSurroundingItems(location, spawnOdds, new LargeFruit());

    }
}
