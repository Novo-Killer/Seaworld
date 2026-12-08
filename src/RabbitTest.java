import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RabbitTest {

    @Test
    void constructorInitializesRabbitState() {
        Rabbit rabbit = new Rabbit();

        assertEquals(0, rabbit.age);
        assertEquals(89.0, rabbit.energy, 0.0);
        assertFalse(rabbit.hasEaten);
    }

    @Test
    void actEatsNearbyGrassAndMovesToItsLocation() {
        World world = new World(5);
        Location rabbitLocation = new Location(2, 2);
        Location grassLocation = new Location(2, 3);
        Rabbit rabbit = new Rabbit();
        Grass grass = new Grass();
        world.setTile(rabbitLocation, rabbit);
        world.setTile(grassLocation, grass);
        world.setCurrentLocation(rabbitLocation);

        rabbit.act(world);

        assertFalse(world.contains(grass));
        assertEquals(grassLocation, world.getLocation(rabbit));
        assertTrue(rabbit.hasEaten);
        assertEquals(84.0, rabbit.energy, 0.0);
    }

    @Test
    void actRemovesRabbitAfterItExceedsMaximumLifespan() {
        World world = new World(5);
        Location location = new Location(2, 2);
        Rabbit rabbit = new Rabbit();
        rabbit.age = 13;
        rabbit.energy = 0;
        world.setTile(location, rabbit);
        world.setCurrentLocation(location);

        rabbit.act(world);

        assertFalse(world.isOnTile(rabbit));
        assertEquals(14, rabbit.age);
    }
}