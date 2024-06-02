package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.LargeFruit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static game.spawners.Spawnable.random;

/**
 * Abstract Class to be able to create the Inheritree
 * Created by:
 * @author kylepatocs
 */
public abstract class Inheritree extends Ground{

    protected int age = 0;
    protected Item dropableItem;
    protected List<InheritreeGrowthStage> growthStages;

    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param dropableItem the Item that the tree is able to drop onto the ground
     * @param growthStages List of all stages that the tree will go through in its lifecycle
     */
    public Inheritree(char displayChar, Item dropableItem, List<InheritreeGrowthStage> growthStages) {
        super(displayChar);
        this.dropableItem = dropableItem;
        this.growthStages = growthStages;
    }

    /**
     * Constructor
     * @param displayChar character to display for this type of terrain
     * @param growthStages List of all stages that the tree will go through in its lifecycle
     */

    public Inheritree(char displayChar, List<InheritreeGrowthStage> growthStages) {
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
     * Evolve the tree into its next form given the designed lifecycle
     * @param nextEvolution The evolution that the tree needs to transform into.
     * @param location The positioning of the tree on the map
     */

    public void evolveTree(InheritreeGrowthStage nextEvolution, Location location) {

    }

    /**
     * Gets the int age of the tree
     * @return int age of tree
     */
    public int getAge() {
        return age;
    }

    public void setAge(int newAge) {
        age = newAge;
    }

    /**
     * Gets the list of all current growth stages that the tree needs to go through
     * @return The list of all growth stages
     */
    public List<InheritreeGrowthStage> getGrowthStages() {
        return growthStages;
    }

    /**
     * Sets the list of growth stages to a particular combination.
     */
    public void setGrowthStages(List<InheritreeGrowthStage> defaultGrowthStages){
        growthStages = defaultGrowthStages;
    }

}
