import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(Factory.adapt(new Cat()));
        animals.add(Factory.adapt(new Bird()));
        for (Animal animal:animals) {
            animal.makeSound();
            animal.move();
            System.out.println(" ");
        }
    }
}

