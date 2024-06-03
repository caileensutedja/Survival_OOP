package game.monologues;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.AIDevice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Public class MonologueAiDevice for the monologues of the AIDevice.
 * Created by:
 * @author Rafienotsleeping
 * Modified by:
 * @author caileensutedja
 */
public class MonologueAiDevice
{
    private static final Random random = new Random();

    /**
     * Method to get the monologue options.
     * @param player The player or actor.
     * @return One of the monologue options.
     */
    public static String getMonologue(Actor player) {
        List<String> monologues = new ArrayList<>(Arrays.asList(
                "The factory will never gonna give you up, valuable player!",
                "We promise we never gonna let you down with a range of staff benefits.",
                "We never gonna run around and desert you, dear player!"
        ));
        if (player.getItemInventory().size() > 10) {
            monologues.add("We never gonna make you cry with unfair compensation.");
        }
        if (player.getBalance() > 50) {
            monologues.add("Trust is essential in this business. We promise we never gonna say goodbye to a valuable player like you.");
        }
        if (player.getAttribute(BaseActorAttributes.HEALTH) < 2) {
            monologues.add("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        }
        return monologues.get(random.nextInt(monologues.size()));
    }

}

