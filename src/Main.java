import itumulator.executable.DisplayInformation;
import itumulator.executable.Program;
import itumulator.world.Location;
import itumulator.world.World;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int size = 10;
        Program p = new Program(5, 800, 50);

        World w = p.getWorld();

        // w.setTile(new Location(0, 0), new <MyClass>());

        // p.setDisplayInformation(<MyClass>.class, new DisplayInformation(<Color>, "<ImageName>"));

//        Program p = startWorldWithFile("t1-1a.txt");

//        World w = p.getWorld();

        p.setDisplayInformation(Bear.class, new DisplayInformation(Color.black, "bear"));
        p.setDisplayInformation(Cadaver.class, new DisplayInformation(Color.black, "carcass"));
        p.setDisplayInformation(Bush.class, new DisplayInformation(Color.red, "bush"));

        new Bear(w);
        new Bush(w);

        p.show();
    }


    private static Program startWorldWithFile(String fileName) {
        File f = new File(String.format("Data/week-1/%s", fileName));

        try (Scanner myReader = new Scanner(f)) {
            Program p = new Program(Integer.parseInt(myReader.nextLine()), 800, 75);
            World w = p.getWorld();

            while (myReader.hasNextLine()) {
                String[] s = myReader.nextLine().split(" ");
                if (s.length == 1) {
                    continue;
                }
                String entity = s[0];

                String rawAmount = s[1];
                int amount;
                if (rawAmount.contains("-")) {
                    Random r = new Random();
                    String[] between = rawAmount.split("-");

                    amount = r.nextInt(Integer.parseInt(between[0]), Integer.parseInt(between[1]));
                } else {
                    amount = Integer.parseInt(rawAmount);
                }

                Object entityClass = null;
                WolfPack pack = new WolfPack();
                for (int i = 0; i < amount; i++) {
                    switch (entity) {
                        case "rabbit":
                            entityClass = new Rabbit();
                            break;
                        case "grass":
                            entityClass = new Grass();
                            break;
                        case "wolf":
                            entityClass = new Wolf(pack);
                            break;
                        case "burrow":
                            entityClass = new RabbitBurrow(w);
                            break;
                        default:
                            System.out.println("Cannot resolve the system: " + entity);
                    }
                    Random random = new Random();
                    int xCord = random.nextInt(w.getSize());
                    int yCord = random.nextInt(w.getSize());
                    Location l = new Location(xCord, yCord);

                    while (w.getTile(l) != null) {
                        xCord = random.nextInt(w.getSize());
                        yCord = random.nextInt(w.getSize());
                        l = new Location(xCord, yCord);
                    }
                    w.setTile(l, entityClass);
                }
            }
            return p;

        } catch (FileNotFoundException e) {
            System.out.println(String.format("File not found with error message: %s", e.getMessage()));
//            throw e;
            return null;
        }
    }
}