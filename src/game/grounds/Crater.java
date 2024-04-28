package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.spawners.Spawnable;

public class Crater extends Ground {
    private Spawnable spawnable;
    /**
     * Default Constructor.
     *
     */
    public Crater() {
        super('u');
    }

    public Crater(Spawnable spawnable) {
        super('u');
        this.spawnable = spawnable;

    }

    /**
     * On each tick attempts to spawn a new actor
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        Location spawnSquare = spawnable.determineSpawnSquare(location);
        if (spawnSquare != null) {
            spawnable.spawnActors(spawnSquare);
        }
    }
}
