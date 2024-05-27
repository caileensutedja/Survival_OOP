package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

public class SellItemAction extends Action
{
    private Item item;
    private Random random = new Random();

    public SellItemAction(Item item){
        this.item = item;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        String itemName = item.getName();
        int price = calculatePrice(itemName);

        if (price > 0) {
            actor.addBalance(price);
            actor.removeItemFromInventory(item);
            return actor + " sold " + itemName + " for " + price + " credits.";
        } else if (price == 0) {
            actor.removeItemFromInventory(item);
            return actor + " handed over " + itemName + " without receiving any credits.";
        } else { // Special case for lethal items
            map.removeActor(actor); // Assumes the actor can be removed from the map
            return actor + " was killed instantly while trying to sell " + itemName + ".";
        }
    }
    private int calculatePrice(String itemName) {
        double chance = random.nextDouble();

        if ("Large bolts".equals(itemName)) {
            return 25;
        } else if ("Metal sheets".equals(itemName)) {
            return chance < 0.6 ? 10 : 20;
        } else if ("Large fruits".equals(itemName)) {
            return 30;
        } else if ("Jars of pickles".equals(itemName)) {
            return chance < 0.5 ? 50 : 25;
        } else if ("Metal pipes".equals(itemName)) {
            return 35;
        } else if ("Pots of gold".equals(itemName)) {
            return chance < 0.25 ? 0 : 500;
        } else if ("Toilet paper rolls".equals(itemName)) {
            return chance < 0.5 ? -1 : 1;
        } else {
            return -1;  // Indicates item cannot be sold
        }
    }
    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + item;
    }
}
