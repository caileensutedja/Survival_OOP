package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.SmallFruit;

import java.util.ArrayList;
import java.util.List;

/**
 * Sapling State of the Inheritree
 *
 * Created By:
 * @author kylepatocs
 */

public class InheritreeSapling extends Inheritree{
    private final int spawnOdds = 30;
    private final char displayCharacter = 't';
    private int evolutionAge = 6;

    /**
     * Default Constructor
     */

    public InheritreeSapling() {
        super('t', new SmallFruit(), new ArrayList<InheritreeGrowthStage>());
    }

    /**
     * Constructor
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */
    public InheritreeSapling(List<InheritreeGrowthStage> growthStages) {
        super('t', new SmallFruit(), growthStages);
    }
    /**
     * Modifiable Constructor
     * @param DisplayChar display character to be shown on the map
     * @param dropableItem the Item that is dropped by the inheritree
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */
    public InheritreeSapling(char DisplayChar, Item dropableItem, List<InheritreeGrowthStage> growthStages) {
        super(DisplayChar, dropableItem, growthStages);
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
        if (super.getAge() == evolutionAge) {
            System.out.println(super.getGrowthStages());
            if (!super.getGrowthStages().isEmpty()) {
                InheritreeGrowthStage nextEvolution = super.getGrowthStages().get(0);
                super.evolveTree(nextEvolution, location);
            }
        }

    }

}
