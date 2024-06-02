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
    private int evolutionAge = 5;

    /**
     * Default Constructor
     */

    public InheritreeSapling() {
        super('t', new SmallFruit(), new ArrayList<InheritreeGrowthStages>());
    }

    public InheritreeSapling(List<InheritreeGrowthStages> growthStages) {
        super('t', new SmallFruit(), growthStages);
    }
    /**
     * Modifiable Constructor
     * @param DisplayChar display character to be shown on the map
     * @param dropableItem the Item that is dropped by the inheritree
     */
    public InheritreeSapling(char DisplayChar, Item dropableItem, List<InheritreeGrowthStages> growthStages) {
        super(DisplayChar, dropableItem, growthStages);
    }

    public InheritreeSapling(int fullyGrownAge){
        super('t', new SmallFruit(),  new ArrayList<InheritreeGrowthStages>());
        this.evolutionAge = fullyGrownAge;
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
            if (!super.getGrowthStages().isEmpty()) {
                InheritreeGrowthStages nextEvolution = super.getGrowthStages().get(0);
                super.evolveTree(nextEvolution, location);
            }

            //inheritreeGrow(location);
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
