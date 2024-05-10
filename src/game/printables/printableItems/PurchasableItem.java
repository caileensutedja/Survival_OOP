package game.printables.printableItems;


import edu.monash.fit2099.engine.actors.Actor;

import java.util.Random;

public interface PurchasableItem {

    Random random = new Random();
    boolean attemptPurchase(Actor target);

    String getItemName();

    int getPrice();

    int getProbability();

    void setBackOriginalPrice();
}
