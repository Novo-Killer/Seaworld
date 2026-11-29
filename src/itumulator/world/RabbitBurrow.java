package itumulator.world;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class RabbitBurrow implements NonBlocking {

    Location location;
    World world;

    // List<Rabbit> rabbits;
    List<RabbitBurrow> exits = new ArrayList<>();

    // Fil initialisere et hul (tilfældig placering)
    public RabbitBurrow(World world) {
        this.world = world;
        Random r = new Random();
        int x = r.nextInt(world.getSize());
        int y = r.nextInt(world.getSize());
        Location location = new Location(x, y);
        this.location = location;
        if (world.containsNonBlocking(location)) return;
        world.setTile(location, this);
        exits.add(this);
    }

    // Kaniner graver huller
    public RabbitBurrow(World world, Location location) { // Rabbit rabbit
        this.world = world;
        this.location = location;
        if (world.containsNonBlocking(location)) return;
        world.setTile(location, this);
        exits.add(this);
        // rabbits.add(rabbit);
    }

    public void addExit(Location location) {
        if (!world.containsNonBlocking(location)) {
            RabbitBurrow rb = new RabbitBurrow(world, location); // rabbit
            exits.add(rb);
        }
    }

//    public void addRabbit(Rabbit rabbit) {
//        if (!rabbits.contains(rabbit)) rabbits.add(rabbit);
//    }

//    public void removeRabbit(Rabbit rabbit) {
//        if (rabbits.contains(rabbit)) rabbits.remove(rabbit);
//    }

//    public void setRabbit(Rabbit rabbit) {
//        this.rabbit = rabbit;
//    }

    public Location getLocation() { return location; }

    public List<RabbitBurrow> getExits() { return exits; }

}
