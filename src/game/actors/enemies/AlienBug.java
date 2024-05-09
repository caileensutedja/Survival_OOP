package game.actors.enemies;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Player;
import game.behaviours.FollowBehaviour;
import game.behaviours.PickupBehaviour;
import game.behaviours.WanderBehaviour;

import java.util.Random;

/**
 * Represents an Alien Bug Class
 *
 * Created By:
 * @author FIT2099 Team
 * Modified By:
 * @author Callista Cleine
 * @author Rafie
 */
public class AlienBug extends HostileMob
{
    static Random random = new Random();
    /**
     * Constructor to create an Alien Bug with specified name, display character, and hit points.
     *
     * @param name the name of the Alien Bug
     * @param displayChar the character that represents the Alien Bug on the game map
     * @param hitPoints the initial hit points of the Alien Bug
     */

    public AlienBug(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Constructor to create an Alien Bug that can interact with a player. This constructor initializes
     * the Alien Bug with behaviors like wandering, following the given player, and picking up items.
     *
     * @param player the Player that the Alien Bug will follow
     */
    public AlienBug(Player player) {
        super("Feature-" + random.nextInt(0,999), 'a', 2);
        this.behaviours.put(999, new WanderBehaviour());
        this.behaviours.put(2, new FollowBehaviour(player));
        this.behaviours.put(1, new PickupBehaviour());
    }

    /**
     * Handles the event when the Alien Bug becomes unconscious. This method causes the Alien Bug to
     * drop all items it is carrying onto its current location on the map. This method is specific to
     * when an Alien Bug is defeated by a particular actor.
     *
     * @param actor the Actor responsible for defeating the Alien Bug
     * @param map the GameMap containing the location of the Alien Bug
     * @return the result of becoming unconscious, potentially including a message or effect
     */
    @Override
    public String unconscious(Actor actor, GameMap map)
    {
        Location location = map.locationOf(this);
        for (Item item : this.getItemInventory())
        {
            location.addItem(item);
        }
        return super.unconscious(map);
    }

    /**
     * Handles the event when the Alien Bug becomes unconscious. This method causes the Alien Bug to
     * drop all items it is carrying onto its current location on the map. This method does not specify
     * which Actor caused the Alien Bug to become unconscious.
     *
     * @param map the GameMap containing the location of the Alien Bug
     * @return the result of becoming unconscious, potentially including a message or effect
     */
    @Override
    public String unconscious(GameMap map)
    {
        Location location = map.locationOf(this);
        for (Item item : this.getItemInventory())
        {
            location.addItem(item);
        }
        return super.unconscious(map);
    }


}
