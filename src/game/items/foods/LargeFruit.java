package game.items.foods;

import edu.monash.fit2099.engine.items.Item;
import game.actors.Status;

/**
 * LargeFruit object
 *
 * Created by:
 * @author kylepatocs
 */
public class LargeFruit extends Fruit {
    /**
     * Default Constructor
     */
    public LargeFruit() {
        super("Large Fruit", 'O', true, 2);
    }

    /**
     * Modifiable Constructor
     * @param name name of fruit
     * @param displayChar fruits display character
     * @param portability is the fruit portable
     * @param healthRestore health amount that is restored upon eating
     * @param consumable is the fruit consumable
     */
    public LargeFruit(String name, char displayChar, boolean portability, int healthRestore, boolean consumable) {
        super(name, displayChar, portability, healthRestore);
    }
}
