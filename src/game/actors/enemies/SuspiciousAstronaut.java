package game.actors.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackPlayerBehaviour;
import game.behaviours.WanderBehaviour;

/**
 * A class that represents a Suspicious Astronaut
 */
public class SuspiciousAstronaut extends HostileMob
{
    /**
     * Default constructor which creates a Suspicious Astronaut with predefined attributes.
     */
    public SuspiciousAstronaut()
    {
        super("Suspicious Astronaut", 'ඞ', 99);
        this.behaviours.put(1, new AttackPlayerBehaviour());
        this.behaviours.put(999, new WanderBehaviour());
        this.mobBaseDamage = 99;
        this.mobAttackVerb = "bonk!";
        this.mobHitRate = 100;


    }

    /**
     * Constructs a Suspicious Astronaut with customizable attributes.
     * This constructor allows for specifying the name, display character, initial hit points, base damage,
     * attack verb, and hit rate, providing flexibility in how the astronaut is initialized.
     *
     * @param name        the name of the Astronaut
     * @param displayChar the character that will represent the Astronaut in the display
     * @param hitPoints   the Astronaut's starting hit points
     * @param mobBaseDamage the base damage the Astronaut can inflict
     * @param mobAttackVerb the verb used to describe the Astronaut's attacks
     * @param mobHitRate the hit rate of the Astronaut's attacks
     */
    public SuspiciousAstronaut(String name, char displayChar, int hitPoints, int mobBaseDamage, String mobAttackVerb, int mobHitRate)
    {
        super(name, displayChar, hitPoints);
        this.mobBaseDamage = mobBaseDamage;
        this.mobAttackVerb = mobAttackVerb;
        this.mobHitRate = mobHitRate;
    }

    /**
     * Creates new intrinsic weapon based off the Huntsman Spider baseDamage and hitRate
     * @return intrinsicWeapon
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new IntrinsicWeapon(mobBaseDamage, mobAttackVerb, mobHitRate);
    }
}
