import itumulator.world.Location;
import itumulator.world.World;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WolfTest {
    private World world;
    private WolfPack pack;
    private Wolf wolf;

    @BeforeEach
    void setUp() {
        world = new World(5);
        pack = new WolfPack();
        wolf = new Wolf(pack);
    }

    @Test
    void constructorAddsWolfToPack() {
        assertEquals(1, pack.wolves.size());
        assertTrue(pack.wolves.contains(wolf));
    }

    @Test
    void actDoesNothingWhenWolfIsNotInWorld() {
        wolf.energy = 30;

        wolf.act(world);

        assertEquals(30, wolf.energy, 0.0);
    }

    @Test
    void actHuntsNearbyRabbitAndGainsEnergy() {
        Location wolfLocation = new Location(2, 2);
        Location rabbitLocation = new Location(2, 3);
        Rabbit rabbit = new Rabbit();
        wolf.energy = 20;
        world.setTile(wolfLocation, wolf);
        world.setTile(rabbitLocation, rabbit);
        world.setCurrentLocation(wolfLocation);

        wolf.act(world);

        assertFalse(world.contains(rabbit));
        assertEquals(rabbitLocation, world.getLocation(wolf));
        assertEquals(105, wolf.energy, 0.0);
    }

    @Test
    void actRemovesWolfFromPackWhenEnergyRunsOut() {
        Location wolfLocation = new Location(2, 2);
        wolf.energy = 5;
        world.setTile(wolfLocation, wolf);

        wolf.act(world);

        assertNull(world.getTile(wolfLocation));
        assertThrowsExactly(IllegalArgumentException.class, () -> {world.getLocation(wolf);});
        assertFalse(pack.wolves.contains(wolf));
    }
}