package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;
/**
 * Sprout State of the Inheritree
 *
 * Created by:
 * @author kylepatocs
 */

public class InheritreeSprout extends Inheritree{

    private final char DISPLAYCHARACTER = ',';
    private int evolutionAge = 3;
    /**
     * Constructor.
     *
     * @param displayChar  character to display for this type of terrain
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */
    public InheritreeSprout(char displayChar, List<InheritreeGrowthStage> growthStages) {
        super(displayChar, growthStages);
    }

    /**
     * Default Constructor
     */
    public InheritreeSprout(){
        super(',', new ArrayList<InheritreeGrowthStage>());
        List<InheritreeGrowthStage> defaultGrowthStages = new ArrayList<InheritreeGrowthStage>();
        defaultGrowthStages.add(InheritreeGrowthStage.SAPLING);
        defaultGrowthStages.add(InheritreeGrowthStage.YOUNG);
        defaultGrowthStages.add(InheritreeGrowthStage.MATURE);
        super.setGrowthStages(defaultGrowthStages);
    }

    /**
     * Modifiable Constructor
     * @param growthStages a list containing all of the stages that the tree will go through within its lifecycle
     */
    public InheritreeSprout(List<InheritreeGrowthStage> growthStages) {
        super(',', growthStages);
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
