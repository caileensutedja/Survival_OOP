package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

import static game.spawners.Spawnable.random;

/**
 * Item Spawnable Interface
 *
 * Created by:
 * @author kylepatocs
 */
public interface ItemSpawnable {
    /**
     * Spawns items in surrounding squares
     * @param location the location of the inheritree
     * @param spawnOdds the odds of an item being able to be spawned around the tree
     * @param item the item that is being spawned
     */
    default void spawnSurroundingItems(Location location, int spawnOdds, Item item) {
        List<Exit> exits = location.getExits();
        if (random.nextInt(0,100) <= spawnOdds) {
            int randomExit = random.nextInt(0, exits.size() - 1);
            Location spawnSquare = exits.get(randomExit).getDestination();
            if (spawnSquare != null) {
                spawnSquare.addItem(item);
            }
        }
    }

}
