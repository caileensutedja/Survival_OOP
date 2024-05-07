package game.actors.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackPlayerBehaviour;
import game.behaviours.WanderBehaviour;

public class SuspiciousAstronaut extends HostileMob
{
    public SuspiciousAstronaut()
    {
        super("Suspicious Astronaut", 'ඞ', 99);
        this.behaviours.put(1, new AttackPlayerBehaviour());
        this.behaviours.put(999, new WanderBehaviour());


    }

    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the display
     * @param hitPoints   the Actor's starting hit points
     */
    public SuspiciousAstronaut(String name, char displayChar, int hitPoints)
    {
        super(name, displayChar, hitPoints);

    }


}
