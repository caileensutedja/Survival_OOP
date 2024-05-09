package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsumeItemAction;
import game.actors.Status;

/**
 * Abstract class of all fruits that can be created
 *
 * Created By:
 * @author kylepatocs
 * Modified By:
 * @author caileensutedja
 */
public abstract class Food extends Item {
    protected String name;
    protected char displayChar;
    protected boolean portable;
    protected int healthRestore;

    /***
     * Constructor
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Food(String name, char displayChar, boolean portable, int healthRestore) {
        super(name, displayChar, portable);
        this.name = name;
        this.displayChar = displayChar;
        this.portable = portable;
        this.healthRestore = healthRestore;
        this.addCapability(Status.CONSUMABLE);
    }

    /**
     * Creates a consumable action to suggest that all fruit is able to be consumed
     * @param actor the actor that owns the item
     * @return a consume item action
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction = new ConsumeItemAction(actor, this, getHealthRestore());
        actions.add(consumeItemAction);
        return actions;
    }


    /**
     * Gets the health restore amount of the fruit
     * @return int health restore
     */
    public int getHealthRestore(){
        return healthRestore;
    }

}
