package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Drink action class.
 *
 * Created By:
 * @author caileensutedja
 */
public class DrinkAction extends Action {
    private int increaseAmount;
    private String object;

    /**
     * Constructor for the drink action.
     *
     * @param object The object to be drank from.
     * @param increaseAmount The amount of HP to be added.
     */
    public DrinkAction(String object, int increaseAmount){
        this.increaseAmount = increaseAmount;
        this.object = object;
    }

    /**
     * Execute method for the drink action.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return Description that the action has been done.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, this.increaseAmount);
        return actor + "'s maximum health is increased by " + this.increaseAmount;
    }

    /**
     * Menu description
     *
     * @param actor The actor performing the action.
     * @return Description for the drink action class.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " drinks " + this.object;
    }
}