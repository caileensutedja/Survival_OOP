package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

public interface Evolvable {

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
