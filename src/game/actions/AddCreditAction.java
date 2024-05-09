package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Action for actor to add credit.
 *
 * Created By:
 * @author caileensutedja
 */
public class AddCreditAction extends Action {
    private final int credit;
    private final Item item;
    private String verb;
    private String object;

    /**
     * Constructor to initiate the AddCreditAction.
     * @param item: The item to be added
     * @param credit: The number of credits to be added.
     * @param verb: String verb for the menu description.
     * @param object: The object to be interacted with that would add the balance; used in the menu description.
     */
    public AddCreditAction(Item item, int credit, String verb, String object) {
        this.item = item;
        this.credit = credit;
        this.verb = verb;
        this.object = object;
    }

    /**
     * Executing the adding the credit action.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return The statement of the action.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.addBalance(this.credit);
        actor.removeItemFromInventory(item);
        return actor + " got " + this.credit + " credits from " + item;
    }

    /**
     * Menu description.
     *
     * @param actor The actor performing the action.
     * @return The description of the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        if (verb != null){
            return actor + " " + this.verb + " the " + this.object;
        }
        return actor + " opens the " + item;
    }
}
