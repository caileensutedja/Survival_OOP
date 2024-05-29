package game.actors;

import edu.monash.fit2099.engine.actors.Actor;

public class HumanoidFigure extends Actor {
    public HumanoidFigure()
    {
        super("Humanoid Figure", 'H', Integer.MAX_VALUE);
    }

    @Override
    public void hurt(int points) {
        // Override to prevent any damage
        // This method now does nothing, effectively making this actor invulnerable.
    }
    @Override
    public boolean isConscious() {
        return true;
    }
}
