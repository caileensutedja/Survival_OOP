package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;


public class DrinkAction extends Action {
    private int increaseAmount;
    private String object;

    public DrinkAction(String object, int increaseAmount){
        this.increaseAmount = increaseAmount;
        this.object = object;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, this.increaseAmount);
        return actor + "'s maximum health is increased by " + this.increaseAmount;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " drinks " + this.object;
    }
}