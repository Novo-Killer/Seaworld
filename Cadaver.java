import itumulator.world.World;

import java.util.Random;

class Cadaver implements Consumable {
    protected int age;
    protected int deathAge;
    protected final double ENERGYRETURN;
    protected World world;

    public Cadaver(World world, Animal animal) {
        this.world = world;
        ENERGYRETURN = animal.strength * 10;
        age = 0;
        deathAge = 10 + new Random().nextInt(-4, 4);
        if ()
    }

    public void eat() {
        world.delete(this);
    }

    public double energyReturn() {
        return ENERGYRETURN;
    }





}