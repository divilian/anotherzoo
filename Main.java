
import java.util.ArrayList;

public class Main {
    public static void main(String args[]) {
        
        ArrayList<Animal> zoo = new ArrayList<Animal>();
        zoo.add(new Cow());
        zoo.add(new Bird());
        zoo.add(new Duck());
        zoo.add(new Grizzly());

        takeATrip(zoo);

        for (Animal animal: zoo) {
            System.out.println("This animal moved " + animal.totalDistTraveled() + " steps");
        }
    }

    static void printCacophony(ArrayList<Animal> animals) {
        for (Animal animal: animals) {
            System.out.println(animal.makeNoise());
        }
    }

    static void takeATrip(ArrayList<Animal> animals) {
        for (Animal animal: animals) {
            System.out.println(animal.makeNoise());
            animal.move(5);
        }
    }
}
