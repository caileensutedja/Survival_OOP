package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

public class InheritreeSprout extends Inheritree{

    private final char DISPLAYCHARACTER = ',';
    private int evolutionAge = 3;
    /**
     * Constructor.
     *
     * @param displayChar  character to display for this type of terrain
     * @param growthStages
     */
    public InheritreeSprout(char displayChar, List<InheritreeGrowthStages> growthStages) {
        super(displayChar, growthStages);
    }

    /**
     * Default Constructor
     */
    public InheritreeSprout(){
        super(',', new ArrayList<InheritreeGrowthStages>());
        List<InheritreeGrowthStages> defaultGrowthStages = new ArrayList<InheritreeGrowthStages>();
        defaultGrowthStages.add(InheritreeGrowthStages.SAPLING);
        defaultGrowthStages.add(InheritreeGrowthStages.YOUNG);
        defaultGrowthStages.add(InheritreeGrowthStages.MATURE);
        super.setGrowthStages(defaultGrowthStages);
    }

    public InheritreeSprout(List<InheritreeGrowthStages> growthStages) {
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
                InheritreeGrowthStages nextEvolution = super.getGrowthStages().get(0);
                super.evolveTree(nextEvolution, location);
            }
        }
    }
}
