import itumulator.world.Location;
import itumulator.world.NonBlocking;

/**
 * A pack's cave. It is NonBlocking so wolves can stand on the same tile.
 * To make it show up in the GUI, also implement DynamicDisplayInformationProvider
 * (or DisplayInformationProvider) the same way your other classes do,
 * and register it with your DisplayInformation in main.
 */
public class WolfCave implements NonBlocking {
    private final Location location;

    public WolfCave(Location location) {
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }
}