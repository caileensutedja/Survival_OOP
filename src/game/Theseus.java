package game;

import edu.monash.fit2099.engine.actors.Actor;
import game.printables.PurchasableItem;

public class Theseus extends TeleportItem implements PurchasableItem {

    public static final String NAME = "Theseus";
    private int price;
    private int probability;

    /**
     * Default constructor
     */
    public Theseus(){
        super(NAME, '^', false);
        this.price = 100;
        this.probability = 0;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        return false;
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
}
