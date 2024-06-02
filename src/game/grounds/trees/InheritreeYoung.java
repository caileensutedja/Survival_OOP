package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

public class InheritreeYoung extends Inheritree{
    private final char displayCharacter = 'y';
    private int evolutionAge = 5;

    /**
     * Default Constructor
     */
    public InheritreeYoung(){
        super('y', new ArrayList<InheritreeGrowthStages>());
    }

    public InheritreeYoung(char displayChar, List<InheritreeGrowthStages> growthStages) {
        super(displayChar, growthStages);
    }

    public InheritreeYoung(List<InheritreeGrowthStages> growthStages) {
        super('y', growthStages);
    }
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
