package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * Abstract class of all fruits that can be created
 *
 * Created By:
 * @author kylepatocs
 */
public abstract class Fruit extends Item implements Consumable {
    protected String name;
    protected char dispayChar;
    protected boolean portable;
    protected int healthRestore;

    /***
     * Constructor
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Fruit(String name, char displayChar, boolean portable, int healthRestore) {
        super(name, displayChar, portable);
        this.name = name;
        this.dispayChar = displayChar;
        this.portable = portable;
        this.healthRestore = healthRestore;
    }

    /**
     * Creates a consumable action to suggest that all fruit is able to be consumed
     * @param actor the actor that owns the item
     * @return a consume item action
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction = getConsumableAction(actor, this, getHealthRestore());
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
