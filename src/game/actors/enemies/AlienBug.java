package game.actors.enemies;

import edu.monash.fit2099.demo.mars.behaviours.FollowBehaviour;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Player;
import game.behaviours.PickupBehaviour;
import game.behaviours.WanderBehaviour;

public class AlienBug extends HostileMob
{
    public AlienBug(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    public AlienBug(Player player) {
        super("Alien Bug", 'a', 2);
        this.behaviours.put(999, new WanderBehaviour());
        this.behaviours.put(2, new FollowBehaviour(player));
        this.behaviours.put(1, new PickupBehaviour());
    }


    @Override
    public String unconscious(Actor actor, GameMap map)
    {
        Location location = map.locationOf(this);
        for (Item item : this.getItemInventory())
        {
            location.addItem(item);
        }
        return super.unconscious(map);
    }

    @Override
    public String unconscious(GameMap map)
    {
        Location location = map.locationOf(this);
        for (Item item : this.getItemInventory())
        {
            location.addItem(item);
        }
        return super.unconscious(map);
    }
}
