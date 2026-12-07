import itumulator.world.Location;
import itumulator.world.World;

import java.util.*;

public class Animal {
    double energy;
    double strength;

    protected void wander(World world) {
        Set<Location> neighbors = world.getSurroundingTiles();
        move(new Helper().getRandomLocationFromSet(neighbors), world);
    }

    protected Map<Object, List<Location>> getTileClass(World world, Set<Location> nearbyTiles) {
        Map<Object, List<Location>> map = new HashMap<>();
        for (Location tile : nearbyTiles) {
            Object obj = world.getTile(tile);
            if (obj == null) {
                if (!map.containsKey(null)) {
                    map.put(null, new ArrayList<>());
                }
                map.get(null).add(tile);

            } else {
                if (!map.containsKey(obj.getClass())) {
                    map.put(obj.getClass(), new ArrayList<>());
                }
                map.get(obj.getClass()).add(tile);
            }
        }

        return map;
    }

    protected Set<Location> getNearbyTiles(World world) {
        return world.getSurroundingTiles();
    }

    protected void move(Location target, World world) {
        
        if (energy <= 10 || !world.isTileEmpty(target)) {
            return;
        }
        energy -= 10;
        world.move(this, target);
    }

    protected void die(World world) {
        world.remove(this);
        
    }
}
