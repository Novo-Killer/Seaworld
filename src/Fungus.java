import itumulator.world.Location;
import itumulator.world.World;
import java.util.Set;

public class Fungus {
    protected final static int spreadingRadius = 3;
    protected final World world;

    Fungus(World world) {
        this.world = world;
    }

    public void place() {
        world.setTile(world.getLocation(this), this);
    }

    protected void infect(Cadaver cadaver) {
        cadaver.setFungus(this);
    }

    public boolean spread() {
        Set<Location> nearbyTiles = world.getSurroundingTiles(world.getLocation(this), spreadingRadius);
        for (Location location : nearbyTiles) {
            Object tileContent = world.getTile(location);
            if (tileContent instanceof Cadaver cadaver) {
                infect(cadaver);
                return true;
            }
        }
        return false;
    }

    protected void die() {
        if (!spread()) world.delete(this);
    }
}
