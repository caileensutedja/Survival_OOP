package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

/**
 * Evolvable Interface
 *
 * Created by:
 * @author kylepatocs
 */
public interface Evolvable {
    /**
     * Contails all the logic for evolving a tree
     * @param growthStages the stages that the tree will use to grow in its lifecycle
     * @param location the location of the tree
     * @return A new list of growth stages with the current one being removed.
     */
    default List<InheritreeGrowthStage> evolveTree (List<InheritreeGrowthStage> growthStages, Location location) {
        if (!growthStages.isEmpty()) {
            InheritreeGrowthStage nextEvolution = growthStages.get(0);
            growthStages.remove(0);
            switch (nextEvolution) {
                case SPROUT -> location.setGround(new InheritreeSprout(growthStages));
                case SAPLING -> location.setGround(new InheritreeSapling(growthStages));
                case YOUNG -> location.setGround(new InheritreeYoung(growthStages));
                case MATURE -> location.setGround(new InheritreeMature());
            }
            return growthStages;
        }
        return growthStages;
    }

}
