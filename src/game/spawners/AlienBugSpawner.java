package game.spawners;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.enemies.AlienBug;

import java.util.Random;
/**
 * Alien Bug Spawner
 * Determines where and if an Alien Bug will spawn
 *
 * Created by:
 * @author CallistaCleine
 */
public class AlienBugSpawner implements Spawnable
{
    private int spawnOdds = 10;

    /**
     * Modifiable Constructor.
     * @param spawnOdds The odds of the mob spawning, default is 10%.
     */
    public AlienBugSpawner(int spawnOdds) {
        this.spawnOdds = spawnOdds;
    }

    /**
     * Default constructor sets the spawn odds to 10%.
     */
    public AlienBugSpawner() {
    }

    /**
     * Determine what squares the mob will spawn on based on the spawn odds.
     * @param location location of the current ground
     * @return spawn location if the odds are met, otherwise null.
     */
    @Override
    public Location determineSpawnSquare(Location location) {
        if (random.nextInt(0,100) <= spawnOdds) {
            return Spawnable.super.determineSpawnSquare(location);
        }
        return null;
    }
    /**
     * If a spawn square is returned then spawn an Alien Bug on that square
     * @param spawnSquare Location for the newly spawned actor
     */
    @Override
    public void spawnActors(Location spawnSquare) {
        if (!spawnSquare.containsAnActor()) {
            spawnSquare.addActor(new AlienBug());
        }
    }
}
