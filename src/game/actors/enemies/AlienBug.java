package game.actors.enemies;

public class AlienBug extends HostileMob
{
    public AlienBug(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    public AlienBug() {
        super("Alien Bug", 'a', 2);


    }
}
