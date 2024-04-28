package game.spawners;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Random;

/**
 * Interface with functions required for ground objects that can spawn actors around them
 *
 * Created By:
 * @author kylepatocs
 */
public interface Spawnable {
    Random random = new Random();

    /**
     * Determines whether an object will spawn and where it will spawn
     * @param location location of the current ground
     * @return either a square for an object to spawn on or null
     */

    default Location determineSpawnSquare(Location location) {
        List<Exit> exits = location.getExits();
        int randomExit = random.nextInt(0,exits.size() - 1);
        Location spawnSquare = exits.get(randomExit).getDestination();
        return spawnSquare;
    }

    /**
     * Spawns an actor in the desired square
     * @param spawnSquare Location for the newly spawned actor
     */
    void spawnActors(Location spawnSquare);

}

