package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;
/**
 * Young State of the Inheritree
 *
 * Created by:
 * @author kylepatocs
 */
public class InheritreeYoung extends Inheritree{
    private final char displayCharacter = 'y';
    private int evolutionAge = 5;

    /**
     * Default Constructor
     */
    public InheritreeYoung(){
        super('y', new ArrayList<InheritreeGrowthStage>());
    }

    /**
     * Modifiable constructor
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */

    public InheritreeYoung(List<InheritreeGrowthStage> growthStages) {
        super('y', growthStages);
    }

    /**
     * The status of the tree at every game turn
     * This code runs each game turn
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        if (super.getAge() == evolutionAge) {
            if (!super.getGrowthStages().isEmpty()) {
                InheritreeGrowthStage nextEvolution = super.getGrowthStages().get(0);
                super.evolveTree(nextEvolution, location);
            }
        }
    }

}
