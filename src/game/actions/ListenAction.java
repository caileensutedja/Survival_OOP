package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.AIDevice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * ListenAction class to listen to monologues.
 * @author caileensutedja
 */
public class ListenAction extends Action {
    private AIDevice aiDevice;
    private Random random = new Random();

    /**
     * Constructor for listen action.
     * @param aiDevice the AI Device.
     */
    public ListenAction(AIDevice aiDevice) {
        this.aiDevice = aiDevice;
    }

    /**
     * Override method to execute getting the monologue.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return the monologue.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return getMonologue(actor);
    }

    /**
     * Method to choose which monologue to return based on the player's current conditions.
     * @param player the player who had the item.
     * @return the monologue.
     */
    private String getMonologue(Actor player){
        ArrayList<String> monologues = new ArrayList<>(Arrays.asList(
                "The factory will never gonna give you up, valuable intern!",
                "We promise we never gonna let you down with a range of staff benefits.",
                "We never gonna run around and desert you, dear intern!"
        ));
        if (player.getItemInventory().size() > 10){
            monologues.add("We never gonna make you cry with unfair compensation.");
        }
        if (player.getBalance() > 50){
            monologues.add("Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.");
        }
        if (player.getAttribute(BaseActorAttributes.HEALTH) < 2){
            monologues.add("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        }
        return monologues.get(random.nextInt(monologues.size()));
    }

    /**
     * Override method to show the menu description.
     * @param actor The actor performing the action.
     * @return the menu description of listen action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Listen to the AI device monologue";
    }
}
