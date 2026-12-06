import itumulator.simulator.Actor;
import itumulator.world.Location;
import itumulator.world.World;

import java.util.*;


public class Rabbit extends Animal implements Actor {

    int age;
    boolean hasEaten;
    private final int deathAge;
    private boolean isInHole;

    RabbitBurrow hole;

    public Rabbit() {
        super.strength = 1;
        age = 0;
        isInHole = false;
        energy = calculateEnergy(0);
        this.deathAge = new Random().nextInt(5) + 8;
    }

    @Override
    public void act(World world) {
        Map<Object, List<Location>> classMap = null;
        if (!isInHole) {
            Set<Location> nearbyTiles = getNearbyTiles(world);
            classMap = getTileClass(world, nearbyTiles);

            energy += 5;

            Location targetLocation = nextLocation(classMap);
            if (targetLocation != null) {
                Object tile = world.getTile(targetLocation);
                if (tile != null && tile.getClass() == Grass.class) {
                    world.delete(tile);
                    hasEaten = true;
                }
                move(targetLocation, world);
            }
            if (age > 0) {
                reproduce(world, classMap);
            }
        }


        if (hole == null) {
            Location holeLocation = searchForHole(classMap);
            if (holeLocation != null) {
                hole = (RabbitBurrow) world.getTile(holeLocation);
            } else if (world.getNonBlocking(world.getLocation(this)) == null) {
                hole = new RabbitBurrow(world, world.getLocation(this));
            }
        } else if (!world.isDay() && !isInHole) {
            enterHole(world);
        } else if (isInHole) {
            exitHole(world);
        }



        checkForDeath(world);
        age += 1;

    }

    private void checkForDeath(World world) {
        if (age > this.deathAge) {
            super.die(world);
        }
    }

    private List<Location> searchForFood(World world, Set<Location> tileset) {
        List<Location> grassTiles = new ArrayList<>();
        for (Location tile : tileset) {
            if (world.getTile(tile).getClass() == Grass.class) {
                grassTiles.add(tile);
            }
        }
        return grassTiles;
    }


    private Location nextLocation(Map<Object, List<Location>> map) {
        List<Location> targets;
        if (map.get(Grass.class) != null) {
            targets = map.get(Grass.class);
        } else {
            targets = map.get(null);
        }
        if (targets.isEmpty()) {
            return null;
        }
        int randomTileIndex = new Random().nextInt(targets.size());


        return targets.get(randomTileIndex);

    }

    private double calculateEnergy(int a) {
        return Math.pow(-(a-5), 2) + 8*2*4;
    }


    private void enterHole(World world) {
        world.remove(this);
        hole.addRabbit(this);
        isInHole = true;
    }

    private void exitHole(World world) {
        world.setTile(world.getLocation(hole), this);
        energy = calculateEnergy(age);
        isInHole = false;
    }



    private void reproduce(World world, Map<Object, List<Location>> map) {
        if (energy <= 30) {
            return;
        }
        energy -= 30;
        if (map.containsKey(Rabbit.class)) {
            for (Location l : map.get(Rabbit.class)) {
                Rabbit r = (Rabbit) world.getTile(l);
                if (r.age > 0 && map.containsKey(null)) {
                    world.setTile(map.get(null).get(0), new Rabbit());
                }
            }
        }
    }


    private Location searchForHole(Map<Object, List<Location>> map) {
        if (map.containsKey(RabbitBurrow.class)) {
            List<Location> holes = map.get(RabbitBurrow.class);


            Random r = new Random();

            return holes.get(r.nextInt(holes.size()));
        }
        return null;
    }


}
