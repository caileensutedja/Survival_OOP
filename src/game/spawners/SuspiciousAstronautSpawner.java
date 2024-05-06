package game.spawners;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.enemies.HuntsmanSpider;
import game.actors.enemies.SuspiciousAstronaut;

/**
 * Suspicious Astronaut Spawner
 * Determines where and if a Suspicious Astronaut will spawn
 *
 * Created by:
 * @author kylepatocs
 */
public class SuspiciousAstronautSpawner implements Spawnable{

    private int spawnOdds = 5;

    /**
     * Modifiable Constructor.
     * @param spawnOdds The odds of the mob spawning.
     */
    public SuspiciousAstronautSpawner(int spawnOdds) {
        this.spawnOdds = spawnOdds;
    }

    /**
     * Default constructor.
     * Always leaves the astronaut spawn odds as 5%
     */
    public SuspiciousAstronautSpawner(){
    }

    /**
     * Determine what squares the mob will spawn on
     * @param location location of the current ground
     * @return spawn location
     */
    @Override
    public Location determineSpawnSquare(Location location) {
        if (random.nextInt(0,100) <= spawnOdds) {
            return Spawnable.super.determineSpawnSquare(location);
        }
        return null;
    }

    /**
     * If a spawns square is returned then spawn a Huntsman Spider on that square
     * @param spawnSquare Location for the newly spawned actor
     */
    @Override
    public void spawnActors(Location spawnSquare) {
        if (!spawnSquare.containsAnActor()) {
            spawnSquare.addActor(new SuspiciousAstronaut());
        }
    }
}
