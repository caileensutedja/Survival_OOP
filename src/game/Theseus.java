package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.printables.PurchasableItem;

public class Theseus extends TeleportItem implements PurchasableItem {

    public static final String NAME = "Theseus";
    private int price;
    private int probability;

    /**
     * Default constructor
     */
    public Theseus(){
        super(NAME, '^', true);
        this.price = 100;
        this.probability = 0;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.getPrice());
        target.addItemToInventory(new Theseus());
        return true;
    }

    @Override
    public String getItemName() {
        return NAME;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getProbability() {
        return this.probability;
    }

    @Override
    public void setBackOriginalPrice() {
    }

    public ActionList allowableActions(Location location){
        ActionList actions = new ActionList();
        actions.add(new TeleportAction(this, location));
        return actions;
    }
}
