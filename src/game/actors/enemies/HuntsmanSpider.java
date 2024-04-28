package game.actors.enemies;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackPlayerBehaviour;
import game.behaviours.WanderBehaviour;

/**
 * HuntsmanSpider individual Mob Class
 *
 * Created By:
 * @author FIT2099 Team
 * Modified By:
 * @author kylepatocs
 */
public class HuntsmanSpider extends HostileMob {

    /**
     * Default Constructor
     */
    public HuntsmanSpider() {
        super("Huntsman Spider", '8', 1);
        this.behaviours.put(1, new AttackPlayerBehaviour());
        this.behaviours.put(999, new WanderBehaviour());
        this.mobBaseDamage = 1;
        this.mobAttackVerb = "attacks";
        this.mobHitRate = 25;
        getIntrinsicWeapon();
    }

    /**
     * Constructor to create new type of huntsman spider
     * @param name name of spider
     * @param displayChar maps display character
     * @param hitPoints the HP of the spider
     * @param mobBaseDamage the base damage that the spider is able to do
     * @param mobAttackVerb the verb that is shown when the mob attacks
     * @param mobHitRate the percentage chance of the mob hitting enemy
     */
    public HuntsmanSpider(String name, char displayChar, int hitPoints, int mobBaseDamage, String mobAttackVerb, int mobHitRate) {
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
