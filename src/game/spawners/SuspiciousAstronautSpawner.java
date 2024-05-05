package game.spawners;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.enemies.HuntsmanSpider;
import game.actors.enemies.SuspiciousAstronaut;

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
     * Always leaves the spider spawn odds as 5%
     */
    public SuspiciousAstronautSpawner(){
    }

    @Override
    public Location determineSpawnSquare(Location location) {
        if (random.nextInt(0,100) <= spawnOdds) {
            return Spawnable.super.determineSpawnSquare(location);
        }
        return null;
    }

    @Override
    public void spawnActors(Location spawnSquare) {
        if (!spawnSquare.containsAnActor()) {
            spawnSquare.addActor(new SuspiciousAstronaut());
        }
    }
}
