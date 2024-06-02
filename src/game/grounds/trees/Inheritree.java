package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

import static game.spawners.Spawnable.random;

/**
 * Abstract Class to be able to create the Inheritree
 * Created by:
 * @author kylepatocs
 */
public abstract class Inheritree extends Ground{

    protected int age = 0;
    protected Item dropableItem;
    protected List<InheritreeGrowthStages> growthStages;

    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param dropableItem the Item that the tree is able to drop onto the ground
     */
    public Inheritree(char displayChar, Item dropableItem, List<InheritreeGrowthStages> growthStages) {
        super(displayChar);
        this.dropableItem = dropableItem;
        this.growthStages = growthStages;
    }

    public Inheritree(char displayChar, List<InheritreeGrowthStages> growthStages) {
        super(displayChar);
        this.growthStages = growthStages;
    }

    /**
     * The status of the tree at every game turn
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        age = age + 1;
    }

    /**
     * Spawns items in surrounding squares
     * @param location the location of the inheritree
     * @param spawnOdds the odds of an item being able to be spawned around the tree
     * @param item the item that is being spawned
     */
    public void spawnSurroundingItems(Location location, int spawnOdds, Item item) {
        List<Exit> exits = location.getExits();
        if (random.nextInt(0,100) <= spawnOdds) {
            int randomExit = random.nextInt(0, exits.size() - 1);
            Location spawnSquare = exits.get(randomExit).getDestination();
            if (spawnSquare != null) {
                spawnSquare.addItem(item);
            }
        }
    }

    public void evolveTree(InheritreeGrowthStages nextEvolution, Location location) {
        growthStages.remove(0);
        switch (nextEvolution) {
            case SPROUT -> location.setGround(new InheritreeSprout(growthStages));
            case SAPLING -> location.setGround(new InheritreeSapling(growthStages));
            case YOUNG -> location.setGround(new InheritreeYoung(growthStages));
            case MATURE -> location.setGround(new InheritreeMature());
        }
        age = 0;
    }

    /**
     * Gets the int age of the tree
     * @return int age of tree
     */
    public int getAge() {
        return age;
    }


    public List<InheritreeGrowthStages> getGrowthStages() {
        return growthStages;
    }
    public void setGrowthStages(List<InheritreeGrowthStages> defaultGrowthStages){
        growthStages = defaultGrowthStages;
    }

}
