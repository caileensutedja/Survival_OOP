package game.actors.enemies;

public class SuspiciousAstronaut extends HostileMob{
    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the display
     * @param hitPoints   the Actor's starting hit points
     */
    public SuspiciousAstronaut(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    public SuspiciousAstronaut() {
        super("Suspicious Astronaut", 'ඞ', 99);


    }

}
