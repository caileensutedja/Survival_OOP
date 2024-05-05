package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public class AddCreditAction extends Action {
    private final int credit;
    private final Item item;
    private String verb;
    private String object;
    public AddCreditAction(Item item, int credit, String verb, String object) {
        this.item = item;
        this.credit = credit;
        this.verb = verb;
        this.object = object;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.addBalance(this.credit);
        actor.removeItemFromInventory(item);
        return actor + " got " + this.credit + " credits from " + item;
    }

    @Override
    public String menuDescription(Actor actor) {
        if (verb != null){
            return actor + " " + this.verb + " the " + this.object;
        }
        return actor + " opens the " + item;
    }
}
