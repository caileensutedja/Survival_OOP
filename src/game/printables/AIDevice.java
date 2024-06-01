package game.printables;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeItemAction;
import game.actions.ListenAction;

public class AIDevice extends Item implements PurchasableItem {
    private final int PRICE = 50;
    private final int PROBABILITY = 100;
    private int tickSinceLastPayment;
    private int price;

    public AIDevice() {
        super("Astley", 'z', true);
        this.price = PRICE;
        this.tickSinceLastPayment = 0;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.price);
        target.addItemToInventory(new AIDevice());
        return true;
    }

    @Override
    public String getItemName() {
        return "Astley";
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getProbability() {
        return PROBABILITY;
    }

    @Override
    public void setBackOriginalPrice() {
        this.price = PRICE;
    }

    @Override
    public void tick(Location currentLocation, Actor actor)
    {
        if (actor.getItemInventory().contains(this)){
            tickSinceLastPayment++;
            if (tickSinceLastPayment >= 5){
                if(actor.getBalance() > 0){
                    actor.deductBalance(1);
                    tickSinceLastPayment = 0;
                }else {
                    System.out.println("Not enough credit for AI Device subscription fee.");
                }
            }
        }
    }

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        Action consumeItemAction = new ListenAction(this);
        actions.add(consumeItemAction);
        return actions;
    }
}
