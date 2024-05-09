package game.items.foods;

/**
 * SmallFruit Object
 *
 * @author kylepatocs
 */
public class SmallFruit extends Food {
    /**
     * Default Constructor
     */
    public SmallFruit() {
        super("Small Fruit", 'o', true, 1);
    }

    /**
     * Modifiable Constructor
     * @param name name of fruit
     * @param displayChar fruits display character
     * @param portability is the fruit portable
     * @param healthRestore health amount that is restored upon eating
     * @param consumable is the fruit consumable
     */
    public SmallFruit(String name, char displayChar, boolean portability, int healthRestore, boolean consumable) {
        super(name, displayChar, portability, healthRestore);
    }
}
