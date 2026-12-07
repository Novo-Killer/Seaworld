import itumulator.world.World;
import itumulator.world.Location;
import itumulator.world.NonBlocking;
import itumulator.simulator.Actor;


import java.util.Random;

public class Bush implements Actor, Consumable, NonBlocking {
    private int berries;
    private int tries;
    private static final int MAXTRIES = 5;
    private static final int MAXBERRIES = 7;
    private static int ENERGYPERBERRY = 10;

    Bush(World world) {
        berries = 3;
        tries = 0;
        Location l = new Helper().getRandomLocation(world);
        if (world.containsNonBlocking(l)) return;
        world.setTile(l, this);
    }

    private void grow() {
        if (tries >= MAXTRIES && berries <= MAXBERRIES) {
            berries++;
            tries = 0;
            return;
        }

        if (new Random().nextDouble() + 0.05 * tries > 0.5) {
            berries++;
            tries = 0;
            return;
        }
    }

    public int getBerries() {
        return berries;
    }

    public void eat() {
        berries = 0;
    }

    public int energyReturn() {
        return berries * ENERGYPERBERRY;
    }

    @Override
    public void act(World world) {
        grow();
    }


}