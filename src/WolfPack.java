import itumulator.world.Location;
import itumulator.world.World;

import java.util.ArrayList;
import java.util.List;

public class WolfPack {
    List<Wolf> wolves = new ArrayList<>();
    private WolfCave cave;

    public void addWolf(Wolf wolf) {
        if (!wolves.contains(wolf)) wolves.add(wolf);
    }

    public void removeWolf(Wolf wolf) {
        wolves.remove(wolf);
    }

    public boolean hasCave() {
        return cave != null;
    }

    public WolfCave getCave() {
        return cave;
    }

    /** Average position of the pack's wolves currently in the world, or null if there are none. */
    public Location calculatePackAverageLocation(World world) {
        int xSum = 0, ySum = 0, count = 0;

        for (Wolf wolf : wolves) {
            if (!world.contains(wolf)) continue; // dead or not placed yet
            Location l = world.getLocation(wolf);
            xSum += l.getX();
            ySum += l.getY();
            count++;
        }
        if (count == 0) return null;
        return new Location(xSum / count, ySum / count);
    }

    /** Builds the cave on the free tile closest to the pack's average location. */
    public void buildCave(World world) {
        if (cave != null) return;
        Location avg = calculatePackAverageLocation(world);
        if (avg == null) return;

        Location best = null;
        double bestDist = Double.MAX_VALUE;
        int size = world.getSize();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Location l = new Location(x, y);
                if (!world.isTileEmpty(l)) continue;
                double d = Math.pow(x - avg.getX(), 2) + Math.pow(y - avg.getY(), 2);
                if (d < bestDist) {
                    bestDist = d;
                    best = l;
                }
            }
        }
        if (best == null) return;

        cave = new WolfCave(best);
        world.setTile(best, cave);
    }
}